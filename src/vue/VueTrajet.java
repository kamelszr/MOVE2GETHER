package vue;

import java.util.Scanner;

// Responsable : Mehdi
public class VueTrajet {
 private Scanner clavier;

    public VueTrajet(Scanner clavier) {
        this.clavier = clavier;
    }

     public String afficheMenu() {
        System.out.println("1. Publier 2. Chercher "
                + "3. Annuler 4. Terminer 0. Retour");
        return demande("Votre choix");
    }

    public String demande(String question) {
        if (!question.trim().endsWith(":")) {
            question = question + " : ";
        }
        System.out.print(question);
        return clavier.nextLine();
    }

      public void affiche(String message) {
        System.out.println(message);
    }

}
