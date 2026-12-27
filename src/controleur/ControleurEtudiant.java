package controleur;

import modele.BaseDonnees;
import modele.Etudiant;
import vue.VueEtudiant;

// Responsable : Nazim
public class ControleurEtudiant {
    private final VueEtudiant vue;

    public ControleurEtudiant(VueEtudiant vue) {
        this.vue = vue;
    }

    public Etudiant connecter() {
        BaseDonnees bd = BaseDonnees.instance();
        if (bd == null) {
            vue.affiche("Erreur BDD non existante");
            return null;
        }

        while (true) {
            String choix = vue.afficheMenu();
            if (choix == null) {
                return null;
            }

            switch (choix.trim()) {
                case "1" -> {
                    Etudiant e = seConnecter(bd);
                    if (e != null) {
                        return e;
                    }
                }
                case "2" -> {
                    Etudiant e = sInscrire(bd);
                    if (e != null) {
                        return e;
                    }
                }
                case "0", "3" -> {
                    return null;
                }
                default -> vue.affiche("choix invalide");
            }
        }
    }

    private Etudiant seConnecter(BaseDonnees bd) {
        String matricule = vue.demande("Matricule : ");
        if (matricule == null || matricule.isBlank()) {
            vue.affiche("Matricule invalide!");
            return null;
        }

        Etudiant e = bd.chercheEtudiant(matricule.trim());
        if (e == null) {
            vue.affiche("Aucun etudiant trouver avec le matricule " + matricule.trim());
            return null;
        }

        vue.affiche("Connexion reussie. Bienvenue " + e.getNom() + " !");
        return e;
    }

    private Etudiant sInscrire(BaseDonnees bd) {
        String matricule = vue.demande("Matricule : ");
        if (matricule == null || matricule.isBlank()) {
            vue.affiche("Le matricule est obligatoire");
            return null;
        }
        matricule = matricule.trim();

        if (bd.chercheEtudiant(matricule) != null) {
            vue.affiche("Un compte existe deja avec ce matricule");
            return null;
        }

        String nom = vue.demande("Nom complet : ");
        String telephone = vue.demande("Telephone : ");
        if (nom == null || nom.isBlank() || telephone == null || telephone.isBlank()) {
            vue.affiche("Le nom et le telephone sont obligatoires");
            return null;
        }

        Etudiant nouveau = new Etudiant(matricule, nom.trim(), telephone.trim());
        bd.ajouteEtudiant(nouveau);
        vue.affiche("Inscription reussie. Bienvenue " + nouveau.getNom() + " !");
        return nouveau;
    }
}
