package vue;

import java.util.Scanner;

// Responsable : Mahio
public class VueReservation {
    private Scanner clavier;
    
   public VueReservation(Scanner clavier) {
        this.clavier = clavier;
    }

    public String afficheMenu() {
        // TODO public String afficheMenu() {
        System.out.println("1. Réserver 2. Mes réservations 3. Annuler "
                + "4. Gérer demandes 5. Noter 0. Retour");
        return demande("Votre choix");
    }
    

    public String demande(String question) {
        System.out.print(question + " : ");
        return clavier.nextLine();
    }

    public void affiche(String message) {
        System.out.println(message);
    }

}
