package controleur;

import java.util.ArrayList;
import java.util.List;
import modele.BaseDonnees;
import modele.Etudiant;
import modele.Reservation;
import modele.Trajet;
import vue.VueNotification;
import vue.VueReservation;

// Responsable : Nazim
public class ControleurReservation {
    private final VueReservation vue;

    public ControleurReservation(VueReservation vue) {
        this.vue = vue;
    }

    public void gerer(Etudiant connecte) {
        if (connecte == null) {
            return;
        }

        BaseDonnees bd = BaseDonnees.instance();
        if (bd == null) {
            vue.affiche("Erreur BDD non existante");
            return;
        }

        while (true) {
            String choix = vue.afficheMenu();
            if (choix == null) {
                return;
            }

            switch (choix.trim()) {
                case "1" -> reserverTrajet(bd, connecte);
                case "2" -> afficherMesReservations(bd, connecte);
                case "3" -> annulerReservation(bd, connecte);
                case "4" -> traiterDemandesConducteur(bd, connecte);
                case "5" -> noterTrajet(bd, connecte);
                case "0" -> {
                    return;
                }
                default -> vue.affiche("Choix invalide");
            }
        }
    }

    private void reserverTrajet(BaseDonnees bd, Etudiant passager) {
        List<Trajet> tous = bd.getTrajets();
        List<Trajet> disponibles = new ArrayList<>();

        if (tous != null) {
            for (Trajet t : tous) {
                if (t != null && t.placesRestantes() > 0 && !estMemeEtudiant(t.getConducteur(), passager)) {
                    disponibles.add(t);
                }
            }
        }

        if (disponibles.isEmpty()) {
            vue.affiche("Aucun trajet disponible");
            return;
        }

        for (int i = 0; i < disponibles.size(); i++) {
            Trajet t = disponibles.get(i);
            String depart = (t.getItineraire() != null) ? t.getItineraire().getDepart() : "?";
            String conducteur = (t.getConducteur() != null) ? t.getConducteur().getNom() : "?";
            vue.affiche((i + 1) + ". Depart : " + depart
                    + " | Date : " + t.getDate()
                    + " | Conducteur : " + conducteur
                    + " | Prix : " + String.format("%.2f", t.getPrix()) + " DA"
                    + " | Places : " + t.placesRestantes());
        }

        int index = lireIndex("Numero du trajet a reserver (0 pour annuler) : ", disponibles.size());
        if (index == -1) {
            return;
        }

        Trajet choisi = disponibles.get(index);
        try {
            Reservation r = choisi.reserver(passager);
            VueNotification notifPassager = new VueNotification(r, passager.getNom());
            r.ajoute(notifPassager);
            if (choisi.getConducteur() != null) {
                VueNotification notifConducteur = new VueNotification(r, choisi.getConducteur().getNom());
                r.ajoute(notifConducteur);
            }
            vue.affiche("Demande de reservation envoyee (etat : " + r.getEtat() + ")");
        } catch (IllegalStateException e) {
            vue.affiche("Impossible de reserver : " + e.getMessage());
        }
    }

    private void afficherMesReservations(BaseDonnees bd, Etudiant passager) {
        List<Reservation> mesRes = getReservationsPassager(bd, passager);
        if (mesRes.isEmpty()) {
            vue.affiche("Vous avez aucune reservation");
            return;
        }

        for (int i = 0; i < mesRes.size(); i++) {
            vue.affiche((i + 1) + ". " + mesRes.get(i));
        }
    }

    private void annulerReservation(BaseDonnees bd, Etudiant passager) {
        List<Reservation> annulables = new ArrayList<>();
        for (Reservation r : getReservationsPassager(bd, passager)) {
            if (Reservation.EN_ATTENTE.equals(r.getEtat()) || Reservation.ACCEPTEE.equals(r.getEtat())) {
                annulables.add(r);
            }
        }

        if (annulables.isEmpty()) {
            vue.affiche("Aucune reservation annulable");
            return;
        }

        for (int i = 0; i < annulables.size(); i++) {
            vue.affiche((i + 1) + ". " + annulables.get(i));
        }

        int index = lireIndex("Numero de la reservation a annuler (0 pour retour) : ", annulables.size());
        if (index == -1) {
            return;
        }

        try {
            annulables.get(index).annuler();
            vue.affiche("Reservation annulee");
        } catch (IllegalStateException e) {
            vue.affiche("Erreur : " + e.getMessage());
        }
    }

    private void traiterDemandesConducteur(BaseDonnees bd, Etudiant conducteur) {
        List<Reservation> enAttente = new ArrayList<>();
        List<Trajet> trajets = bd.getTrajets();

        if (trajets != null) {
            for (Trajet t : trajets) {
                if (t != null && estMemeEtudiant(t.getConducteur(), conducteur) && t.getReservations() != null) {
                    for (Reservation r : t.getReservations()) {
                        if (r != null && Reservation.EN_ATTENTE.equals(r.getEtat())) {
                            enAttente.add(r);
                        }
                    }
                }
            }
        }

        if (enAttente.isEmpty()) {
            vue.affiche("Aucune demande en attente sur vos trajets");
            return;
        }

        for (int i = 0; i < enAttente.size(); i++) {
            vue.affiche((i + 1) + ". " + enAttente.get(i));
        }

        int index = lireIndex("Numero de la demande a traiter (0 pour retour) : ", enAttente.size());
        if (index == -1) {
            return;
        }

        Reservation cible = enAttente.get(index);
        String action = vue.demande("1. Accepter  |  2. Refuser : ");
        if (action == null) {
            return;
        }

        try {
            switch (action.trim()) {
                case "1" -> {
                    cible.accepter();
                    vue.affiche("Reservation acceptee");
                }
                case "2" -> {
                    cible.refuser();
                    vue.affiche("Reservation refusee");
                }
                default -> vue.affiche("Action annulee");
            }
        } catch (IllegalStateException e) {
            vue.affiche("Erreur : " + e.getMessage());
        }
    }

    private void noterTrajet(BaseDonnees bd, Etudiant passager) {
        List<Reservation> aNoter = new ArrayList<>();
        for (Reservation r : getReservationsPassager(bd, passager)) {
            if (Reservation.TERMINEE.equals(r.getEtat()) && r.getAvis() == null && r.getTrajet() != null) {
                aNoter.add(r);
            }
        }

        if (aNoter.isEmpty()) {
            vue.affiche("Aucun trajet termine a noter");
            return;
        }

        for (int i = 0; i < aNoter.size(); i++) {
            vue.affiche((i + 1) + ". " + aNoter.get(i));
        }

        int index = lireIndex("Numero du trajet a noter (0 pour retour) : ", aNoter.size());
        if (index == -1) {
            return;
        }

        int note;
        try {
            note = Integer.parseInt(vue.demande("Note (1 a 5) : ").trim());
        } catch (Exception e) {
            vue.affiche("Note invalide!");
            return;
        }

        if (note < 1 || note > 5) {
            vue.affiche("La note doit etre comprise entre 1 et 5");
            return;
        }

        String commentaire = vue.demande("Commentaire : ");
        try {
            aNoter.get(index).getTrajet().noter(passager, note, commentaire != null ? commentaire.trim() : "");
            vue.affiche("Merci ! Votre avis a ete enregistre");
        } catch (IllegalStateException | IllegalArgumentException e) {
            vue.affiche("Erreur : " + e.getMessage());
        }
    }

    private List<Reservation> getReservationsPassager(BaseDonnees bd, Etudiant passager) {
        List<Reservation> resultat = new ArrayList<>();
        List<Trajet> trajets = bd.getTrajets();
        if (trajets == null) {
            return resultat;
        }

        for (Trajet t : trajets) {
            if (t != null && t.getReservations() != null) {
                for (Reservation r : t.getReservations()) {
                    if (r != null && estMemeEtudiant(r.getPassager(), passager)) {
                        resultat.add(r);
                    }
                }
            }
        }
        return resultat;
    }

    private boolean estMemeEtudiant(Etudiant a, Etudiant b) {
        if (a == null || b == null) {
            return false;
        }
        if (a == b) {
            return true;
        }
        return a.getMatricule() != null && a.getMatricule().equals(b.getMatricule());
    }

    private int lireIndex(String prompt, int max) {
        String saisie = vue.demande(prompt);
        if (saisie == null) {
            return -1;
        }
        try {
            int val = Integer.parseInt(saisie.trim());
            if (val == 0) {
                return -1;
            }
            if (val >= 1 && val <= max) {
                return val - 1;
            }
        } catch (NumberFormatException ignored) {
        }
        vue.affiche("Numero invalide");
        return -1;
    }
}
