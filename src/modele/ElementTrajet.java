package modele;

// Responsable : Mehdi
public abstract class ElementTrajet {
    public abstract String getDepart();
    public abstract double calculeDistance();
    public abstract int calculeDuree();
    public abstract boolean ajoute(ElementTrajet e);
}
