package modele;

public class TarifParKm implements CalculPrix {
    private final double prixAuKm;

    public TarifParKm(double prixAuKm) {
        if (prixAuKm < 0) {
            throw new IllegalArgumentException("Le prix au km ne peut pas être négatif.");
        }
        this.prixAuKm = prixAuKm;
    }

    @Override
    public double calcule(double km, int nbPlaces) {
        return km * prixAuKm;
    }
}