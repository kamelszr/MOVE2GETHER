package modele;

import java.util.ArrayList;
import java.util.List;

// Responsable : Youcef, puis Raouf (Stratégie)
// Un trajet publié par un conducteur
public class Trajet {
    public static final String OUVERT = "ouvert";
    public static final String ANNULE = "annulé";
    public static final String TERMINE = "terminé";

    private Etudiant conducteur;
    private ElementTrajet itineraire; // une étape ou plusieurs (Composite)
    private String date;
    private String heure;
    private int places;
    private CalculPrix tarif;         // la façon de calculer le prix (Stratégie)
    private String etat;
    private List<Reservation> reservations;

    public Trajet(Etudiant conducteur, ElementTrajet itineraire, String date, String heure, int places, CalculPrix tarif) {
        this.conducteur = conducteur;
        this.itineraire = itineraire;
        this.date = date;
        this.heure = heure;
        this.places = places;
        this.tarif = tarif;
        this.etat = OUVERT;
        this.reservations = new ArrayList<>();
    }

    public Etudiant getConducteur() { return conducteur; }
    public ElementTrajet getItineraire() { return itineraire; }
    public String getDate() { return date; }
    public String getHeure() { return heure; }
    public String getEtat() { return etat; }
    public List<Reservation> getReservations() { return reservations; }

    // Le trajet demande le prix au tarif, sans savoir lequel c'est
    public double getPrix() {
        return tarif.calcule(itineraire.calculeDistance(), places);
    }

    // Places proposées moins les réservations acceptées
    public int placesRestantes() {
        if (!etat.equals(OUVERT)) {
            return 0;
        }
        int restantes = places;
        for (Reservation r : reservations) {
            if (r.getEtat().equals(Reservation.ACCEPTEE)) {
                restantes--;
            }
        }
        return restantes;
    }

    public Reservation reserver(Etudiant passager) {
        if (!etat.equals(OUVERT)) {
            throw new IllegalStateException("Ce trajet est " + etat);
        }
        if (passager == conducteur) {
            throw new IllegalStateException("Vous ne pouvez pas réserver votre propre trajet");
        }
        if (placesRestantes() == 0) {
            throw new IllegalStateException("Il n'y a plus de place");
        }
        Reservation r = new Reservation(passager, this);
        reservations.add(r);
        return r;
    }

    // Annule aussi les demandes en attente et les réservations acceptées
    public void annuler() {
        verifierOuvert();
        etat = ANNULE;
        for (Reservation r : reservations) {
            if (r.getEtat().equals(Reservation.EN_ATTENTE) || r.getEtat().equals(Reservation.ACCEPTEE)) {
                r.annuler();
            }
        }
    }

    // Les réservations acceptées sont terminées, les demandes sans réponse sont refusées
    public void terminer() {
        verifierOuvert();
        etat = TERMINE;
        for (Reservation r : reservations) {
            if (r.getEtat().equals(Reservation.ACCEPTEE)) {
                r.terminer();
            } else if (r.getEtat().equals(Reservation.EN_ATTENTE)) {
                r.refuser();
            }
        }
    }

    // La réservation du passager vérifie qu'il n'a pas déjà noté
    public void noter(Etudiant passager, int note, String commentaire) {
        for (Reservation r : reservations) {
            if (r.getPassager() == passager && r.getEtat().equals(Reservation.TERMINEE)) {
                r.noter(new Avis(note, commentaire));
                return;
            }
        }
        throw new IllegalStateException("Vous n'avez pas fait ce trajet, ou il n'est pas terminé");
    }

    private void verifierOuvert() {
        if (!etat.equals(OUVERT)) {
            throw new IllegalStateException("Ce trajet est déjà " + etat);
        }
    }
}
