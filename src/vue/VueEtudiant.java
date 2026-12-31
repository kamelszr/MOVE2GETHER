package vue;

import java.util.Scanner;

// Responsable : Mahio
public class VueEtudiant {
     private Scanner clavier;

    public VueEtudiant(Scanner clavier) {
        this.clavier = clavier;
    }

    public String afficheMenu() {
        System.out.println("1. Connexion 2. Inscription 0. Quitter");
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
