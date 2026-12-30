package modele;

public class TarifFixe implements CalculPrix {
    private final double prix;

    public TarifFixe(double prix) {
        if (prix < 0) {
            throw new IllegalArgumentException("Le prix fixe ne peut pas être négatif.");
        }
        this.prix = prix;
    }

    @Override
    public double calcule(double km, int nbPlaces) {
        return prix;
    }
}