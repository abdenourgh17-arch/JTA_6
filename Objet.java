public abstract class Objet {
    protected String nom;

    public Objet(String nom) {
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }

    public abstract int getPrix();

    public String toString() {
        return nom + " (" + getPrix() + " $)";
    }
}
