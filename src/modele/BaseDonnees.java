package modele;

import java.util.ArrayList;
import java.util.List;


public class BaseDonnees {
    private static BaseDonnees instance;

    private List<Etudiant> etudiants = new ArrayList<>();
    private List<Trajet> trajets = new ArrayList<>();

   
    private BaseDonnees() {
        ajouteDonneesDeDepart();
    }

    public static BaseDonnees instance() {
        if (instance == null) {
            instance = new BaseDonnees();
        }
        return instance;
    }

    public void ajouteEtudiant(Etudiant e) { etudiants.add(e); }

    public void ajouteTrajet(Trajet t) { trajets.add(t); }

   
    public Etudiant chercheEtudiant(String matricule) {
        for (Etudiant e : etudiants) {
            if (e.getMatricule().equals(matricule)) return e;
        }
        return null;
    }

    public List<Trajet> getTrajets() { return trajets; }

    private void ajouteDonneesDeDepart() {
        Etudiant sara = new Etudiant("1001", "Sara", "0550000001");
        Etudiant amine = new Etudiant("1002", "Amine", "0550000002");
        Etudiant yacine = new Etudiant("1003", "Yacine", "0550000003");
        ajouteEtudiant(sara);
        ajouteEtudiant(amine);
        ajouteEtudiant(yacine);

        ajouteTrajet(new Trajet(sara, new Etape("Draria", "USTHB", 23, 40),
                "28/12", "7h30", 3, new TarifParKm(5)));
        ajouteTrajet(new Trajet(amine, new Etape("Kouba", "USTHB", 18, 35),
                "28/12", "8h00", 2, new TarifParKm(5)));
        ajouteTrajet(new Trajet(yacine, new Etape("Cheraga", "USTHB", 25, 45),
                "29/12", "7h45", 1, new TarifParKm(5)));
    }
}
