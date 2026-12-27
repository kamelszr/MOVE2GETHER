package modele;

import java.util.ArrayList;
import java.util.List;
import vue.Observateur;

// Responsable : Nazim
public abstract class Sujet {
    private final List<Observateur> observateurs = new ArrayList<>();

    public void ajoute(Observateur o) {
        if (o != null && !observateurs.contains(o)) {
            observateurs.add(o);
        }
    }

    public void retire(Observateur o) {
        observateurs.remove(o);
    }

    public void notifie() {
        for (Observateur o : new ArrayList<>(observateurs)) {
            o.actualise();
        }
    }
}
