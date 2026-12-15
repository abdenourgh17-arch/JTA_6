// Classe mère de tous les objets du jeu.
// Elle est abstraite car un "objet" tout court n'existe pas : c'est toujours une arme, un gilet, etc.
public abstract class Objet {
    protected String nom;

    public Objet(String nom) {
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }

    // Chaque type d'objet calcule son prix à partir de sa propre statistique
    public abstract int getPrix();

    public String toString() {
        return nom + " (" + getPrix() + " $)";
    }
}
