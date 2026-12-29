package modele;


public class Etudiant {
    private String matricule;
    private String nom;
    private String telephone;

    public Etudiant(String matricule, String nom, String telephone) {
        this.matricule = matricule;
        this.nom = nom;
        this.telephone = telephone;
    }

    public String getMatricule() { return matricule; }
    public String getNom() { return nom; }
    public String getTelephone() { return telephone; }
}
