package modele;

// Un seul morceau de route (la feuille du Composite)
public class Etape extends ElementTrajet {
    private String depart;
    private String arrivee;
    private double km;
    private int minutes;

    public Etape(String depart, String arrivee, double km, int minutes) {
        this.depart = depart;
        this.arrivee = arrivee;
        this.km = km;
        this.minutes = minutes;
    }

    @Override
    public String getDepart() { return depart; }

    @Override
    public double calculeDistance() { return km; }

    @Override
    public int calculeDuree() { return minutes; }

    // Une étape ne contient rien, donc on ne peut rien lui ajouter
    @Override
    public boolean ajoute(ElementTrajet e) { return false; }

    @Override
    public String toString() { return depart + " -> " + arrivee; }
}
