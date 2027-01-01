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
