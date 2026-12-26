package modele;

import java.util.List;

// Responsable : Youcef, puis Raouf à partir du 26
public class Trajet {
    public Trajet(Etudiant conducteur, ElementTrajet itineraire, String date, String heure, int places, CalculPrix tarif) {
        // TODO
    }

    public double getPrix() {
        // TODO
        return 0;
    }

    public ElementTrajet getItineraire() {
        // TODO
        return null;
    }

    public Etudiant getConducteur() {
        // TODO
        return null;
    }

    public String getDate() {
        // TODO
        return null;
    }

    public int placesRestantes() {
        // TODO
        return 0;
    }

    public List<Reservation> getReservations() {
        // TODO
        return null;
    }

    public Reservation reserver(Etudiant passager) {
        // TODO
        return null;
    }

    public void annuler() {
        // TODO
    }

    public void terminer() {
        // TODO
    }

    public void noter(Etudiant passager, int note, String commentaire) {
        // TODO
    }

}
