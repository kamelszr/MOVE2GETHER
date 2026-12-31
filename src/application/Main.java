package application;

import controleur.ControleurEtudiant;
import controleur.ControleurReservation;
import controleur.ControleurTrajet;
import java.util.Scanner;
import modele.Etudiant;
import vue.VueEtudiant;
import vue.VueReservation;
import vue.VueTrajet;

// Responsable : Nazim et Youcef
public class Main {
    public static void main(String[] args) {
        Scanner clavier = new Scanner(System.in);

        VueEtudiant vueEtudiant = new VueEtudiant(clavier);
        VueTrajet vueTrajet = new VueTrajet(clavier);
        VueReservation vueReservation = new VueReservation(clavier);

        ControleurEtudiant controleurEtudiant = new ControleurEtudiant(vueEtudiant);
        ControleurTrajet controleurTrajet = new ControleurTrajet(vueTrajet);
        ControleurReservation controleurReservation = new ControleurReservation(vueReservation);

        
        
        
        System.out.println("=== Move2gether - Covoiturage USTHB ===");

        boolean actif = true;
        while (actif) {
            Etudiant connecte = controleurEtudiant.connecter();
            if (connecte == null) {
                break;
            }

            boolean sessionActive = true;
            while (sessionActive) {
                System.out.println("\n--- Menu Principal (" + connecte.getNom() + ") ---");
                System.out.println("1. Gerer les trajets");
                System.out.println("2. Gerer les reservations");
                System.out.println("3. Se deconnecter");
                System.out.println("0. Quitter");
                System.out.print("Choix : ");

                if (!clavier.hasNextLine()) {
                    actif = false;
                    break;
                }

                String choix = clavier.nextLine().trim();
                switch (choix) {
                    case "1" -> controleurTrajet.gerer(connecte);
                    case "2" -> controleurReservation.gerer(connecte);
                    case "3" -> {
                        System.out.println("Deconnexion reussie");
                        sessionActive = false;
                    }
                    
                    case "0" -> {
                        sessionActive = false;
                        actif = false;
                    }
                    default -> System.out.println("Choix invalide");
                }
            }
        }

        
        
        System.out.println("Arrivederci !");
        clavier.close();
    }
}
