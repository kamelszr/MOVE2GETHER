package modele;

// Responsable : Youcef, puis Nazim (Observateur)
// La demande d'un passager pour un trajet
public class Reservation extends Sujet {
    public static final String EN_ATTENTE = "en attente";
    public static final String ACCEPTEE = "acceptée";
    public static final String REFUSEE = "refusée";
    public static final String ANNULEE = "annulée";
    public static final String TERMINEE = "terminée";

    private Etudiant passager;
    private Trajet trajet;
    private String etat;
    private Avis avis; // null tant que le passager n'a pas noté

    public Reservation(Etudiant passager, Trajet trajet) {
        this.passager = passager;
        this.trajet = trajet;
        this.etat = EN_ATTENTE;
    }

    public Etudiant getPassager() { return passager; }
    public Trajet getTrajet() { return trajet; }
    public String getEtat() { return etat; }
    public Avis getAvis() { return avis; }

    // Le seul endroit où l'état change : les abonnés sont toujours prévenus
    private void changerEtat(String nouvelEtat) {
        this.etat = nouvelEtat;
        notifie();
    }

    public void accepter() {
        if (!etat.equals(EN_ATTENTE)) {
            throw new IllegalStateException("Cette demande est déjà traitée");
        }
        if (trajet.placesRestantes() == 0) {
            throw new IllegalStateException("Il n'y a plus de place");
        }
        changerEtat(ACCEPTEE);
    }

    public void refuser() {
        if (!etat.equals(EN_ATTENTE)) {
            throw new IllegalStateException("Cette demande est déjà traitée");
        }
        changerEtat(REFUSEE);
    }

    public void annuler() {
        if (!etat.equals(EN_ATTENTE) && !etat.equals(ACCEPTEE)) {
            throw new IllegalStateException("Cette réservation ne peut plus être annulée");
        }
        changerEtat(ANNULEE);
    }

    public void terminer() {
        if (!etat.equals(ACCEPTEE)) {
            throw new IllegalStateException("Cette réservation n'est pas acceptée");
        }
        changerEtat(TERMINEE);
    }

    public void noter(Avis avis) {
        if (!etat.equals(TERMINEE)) {
            throw new IllegalStateException("Le trajet n'est pas encore terminé");
        }
        if (this.avis != null) {
            throw new IllegalStateException("Vous avez déjà noté ce trajet");
        }
        this.avis = avis;
    }

    // Ce qui s'affiche dans les listes du menu
    @Override
    public String toString() {
        return passager.getNom() + ", trajet du " + trajet.getDate() + " : " + etat;
    }
}
