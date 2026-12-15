// Une arme augmente l'attaque du personnage qui la porte
public class Arme extends Objet {
    private int degats;

    public Arme(String nom, int degats) {
        super(nom);
        this.degats = degats;
    }

    public int getDegats() {
        return degats;
    }

    public int getPrix() {
        return degats * 10;
    }

    public String toString() {
        return nom + " [dégâts +" + degats + "] (" + getPrix() + " $)";
    }
}
