package vue;

import modele.Reservation;

// Responsable : Mahio
public class VueNotification implements Observateur {
     private Reservation reservation;
    private String destinataire;
    
    public VueNotification(Reservation reservation, String destinataire) {
        // TODO
        this.reservation = reservation;
        this.destinataire = destinataire;
    }

    public void actualise() {
        System.out.println("Message pour " + destinataire
                + " : réservation " + reservation.getEtat());
    }

}
