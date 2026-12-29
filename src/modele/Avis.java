package modele;


public class Avis {
    private int note;
    private String commentaire;

    public Avis(int note, String commentaire) {
        if (note < 1 || note > 5) {
            throw new IllegalArgumentException("La note doit être entre 1 et 5");
        }
        this.note = note;
        this.commentaire = commentaire;
    }

    public int getNote() { return note; }
    public String getCommentaire() { return commentaire; }
}
