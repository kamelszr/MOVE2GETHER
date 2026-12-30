package modele;

public class TarifPartageFrais implements CalculPrix {
    private final double coutAuKm;

    public TarifPartageFrais(double coutAuKm) {
        if (coutAuKm < 0) {
            throw new IllegalArgumentException("Le coût au km ne peut pas être négatif.");
        }
        this.coutAuKm = coutAuKm;
    }

    @Override
    public double calcule(double km, int nbPlaces) {
        int participants = Math.max(1, nbPlaces + 1); // conducteur + places
        return (km * coutAuKm) / participants;
    }
}