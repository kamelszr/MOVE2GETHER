package modele;

import java.util.ArrayList;
import java.util.List;

// Un trajet fait de plusieurs éléments (le composé du Composite)
public class Itineraire extends ElementTrajet {
    private List<ElementTrajet> elements = new ArrayList<>();

    // Le départ de l'itinéraire est le départ du premier élément
    @Override
    public String getDepart() {
        if (elements.isEmpty()) {
            return "";
        }
        return elements.get(0).getDepart();
    }

    // Chaque élément calcule sa distance, l'itinéraire fait la somme
    @Override
    public double calculeDistance() {
        double total = 0;
        for (ElementTrajet e : elements) {
            total += e.calculeDistance();
        }
        return total;
    }

    @Override
    public int calculeDuree() {
        int total = 0;
        for (ElementTrajet e : elements) {
            total += e.calculeDuree();
        }
        return total;
    }

    @Override
    public boolean ajoute(ElementTrajet e) {
        if (e == null || e == this) {
            return false;
        }
        return elements.add(e);
    }

    @Override
    public String toString() {
        String texte = "";
        for (ElementTrajet e : elements) {
            if (!texte.isEmpty()) {
                texte += ", puis ";
            }
            texte += e;
        }
        return texte;
    }
}
