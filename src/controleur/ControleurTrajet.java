package controleur;

import java.util.ArrayList;
import java.util.List;
import modele.BaseDonnees;
import modele.CalculPrix;
import modele.ElementTrajet;
import modele.Etape;
import modele.Etudiant;
import modele.Itineraire;
import modele.TarifFixe;
import modele.TarifParKm;
import modele.TarifPartageFrais;
import modele.Trajet;
import vue.VueTrajet;

// Reçoit les choix de l'écran des trajets et appelle le modèle
public class ControleurTrajet {
    private final VueTrajet vue;

    public ControleurTrajet(VueTrajet vue) {
        this.vue = vue;
    }

    public void gerer(Etudiant connecte) {
        while (true) {
            String choix = vue.afficheMenu().trim();
            switch (choix) {
                case "1" -> publier(connecte);
                case "2" -> chercher();
                case "3" -> annuler(connecte);
                case "4" -> terminer(connecte);
                case "0" -> {
                    return;
                }
                default -> vue.affiche("Choix invalide");
            }
        }
    }

    private void publier(Etudiant conducteur) {
        ElementTrajet itineraire = lireItineraire();
        String date = lireTexte("Date (ex. 05/01) : ");
        String heure = lireTexte("Heure (ex. 7h30) : ");
        int places = lireEntier("Nombre de places : ", 1, 8);
        CalculPrix tarif = lireTarif();

        Trajet t = new Trajet(conducteur, itineraire, date, heure, places, tarif);
        BaseDonnees.instance().ajouteTrajet(t);
        vue.affiche("Trajet publié : " + decrire(t));
    }

    // Une étape : trajet direct. Plusieurs : on les met dans un Itineraire (Composite)
    private ElementTrajet lireItineraire() {
        int nombre = lireEntier("Nombre d'étapes (1 = trajet direct) : ", 1, 10);
        String depart = lireTexte("Quartier de départ : ");
        if (nombre == 1) {
            return lireEtape(depart, lireTexte("Arrivée : "));
        }

        Itineraire itineraire = new Itineraire();
        for (int i = 1; i <= nombre; i++) {
            String arrivee = lireTexte("Arrivée de l'étape " + i + " : ");
            itineraire.ajoute(lireEtape(depart, arrivee));
            depart = arrivee; // l'étape suivante part de là
        }
        return itineraire;
    }

    private Etape lireEtape(String depart, String arrivee) {
        double km = lireNombre("Distance en km : ");
        int minutes = lireEntier("Durée en minutes : ", 1, 1000);
        return new Etape(depart, arrivee, km, minutes);
    }

    // Le conducteur choisit la façon de calculer le prix (Stratégie)
    private CalculPrix lireTarif() {
        vue.affiche("Tarif : 1. Prix fixe 2. Prix au km 3. Partage des frais");
        int choix = lireEntier("Votre choix : ", 1, 3);
        if (choix == 1) {
            return new TarifFixe(lireNombre("Prix par place en DA : "));
        }
        if (choix == 2) {
            return new TarifParKm(lireNombre("Prix au km en DA : "));
        }
        return new TarifPartageFrais(lireNombre("Coût au km en DA : "));
    }

    private void chercher() {
        String quartier = lireTexte("Quartier de départ : ");
        String date = lireTexte("Date (ex. 05/01) : ");

        boolean trouve = false;
        for (Trajet t : BaseDonnees.instance().getTrajets()) {
            if (t.getItineraire().getDepart().equalsIgnoreCase(quartier)
                    && t.getDate().equals(date) && t.placesRestantes() > 0) {
                vue.affiche("- " + decrire(t));
                trouve = true;
            }
        }
        if (!trouve) {
            vue.affiche("Aucun trajet trouvé");
        }
    }

    private void annuler(Etudiant conducteur) {
        Trajet t = choisirMonTrajet(conducteur);
        if (t != null) {
            t.annuler();
            vue.affiche("Trajet annulé, ses réservations aussi");
        }
    }

    private void terminer(Etudiant conducteur) {
        Trajet t = choisirMonTrajet(conducteur);
        if (t != null) {
            t.terminer();
            vue.affiche("Trajet terminé, les passagers peuvent le noter");
        }
    }

    // Affiche les trajets ouverts du conducteur et renvoie celui qu'il choisit
    private Trajet choisirMonTrajet(Etudiant conducteur) {
        List<Trajet> mesTrajets = new ArrayList<>();
        for (Trajet t : BaseDonnees.instance().getTrajets()) {
            if (t.getConducteur() == conducteur && t.getEtat().equals(Trajet.OUVERT)) {
                mesTrajets.add(t);
            }
        }
        if (mesTrajets.isEmpty()) {
            vue.affiche("Vous n'avez aucun trajet ouvert");
            return null;
        }

        for (int i = 0; i < mesTrajets.size(); i++) {
            vue.affiche((i + 1) + ". " + decrire(mesTrajets.get(i)));
        }
        int numero = lireEntier("Numéro du trajet (0 pour retour) : ", 0, mesTrajets.size());
        return numero == 0 ? null : mesTrajets.get(numero - 1);
    }

    private String decrire(Trajet t) {
        return t.getItineraire() + " | " + t.getDate() + " à " + t.getHeure()
                + " | " + t.getItineraire().calculeDistance() + " km, "
                + t.getItineraire().calculeDuree() + " min"
                + " | " + String.format("%.2f", t.getPrix()) + " DA par place"
                + " | Places : " + t.placesRestantes();
    }

    // Les méthodes suivantes redemandent tant que la saisie n'est pas correcte
    private String lireTexte(String question) {
        while (true) {
            String texte = vue.demande(question).trim();
            if (!texte.isEmpty()) {
                return texte;
            }
            vue.affiche("Cette information est obligatoire");
        }
    }

    private int lireEntier(String question, int min, int max) {
        while (true) {
            try {
                int n = Integer.parseInt(vue.demande(question).trim());
                if (n >= min && n <= max) {
                    return n;
                }
            } catch (NumberFormatException e) {
                // ce n'est pas un nombre : on redemande
            }
            vue.affiche("Entrez un nombre entre " + min + " et " + max);
        }
    }

    private double lireNombre(String question) {
        while (true) {
            try {
                double n = Double.parseDouble(vue.demande(question).trim().replace(',', '.'));
                if (n > 0 && n < 100000) {
                    return n;
                }
            } catch (NumberFormatException e) {
                // ce n'est pas un nombre : on redemande
            }
            vue.affiche("Entrez un nombre plus grand que 0");
        }
    }
}
