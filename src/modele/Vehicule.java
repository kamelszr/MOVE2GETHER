package modele;


public class Vehicule {
    private String modele;
    private int places;

    public Vehicule(String modele, int places) {
        this.modele = modele;
        this.places = places;
    }

    public String getModele() { return modele; }
    public int getPlaces() { return places; }
}
