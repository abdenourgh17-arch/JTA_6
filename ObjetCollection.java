// Objet de collection : inutile en combat, mais on peut le revendre à la boutique
public class ObjetCollection extends Objet {
    private int valeur;

    public ObjetCollection(String nom, int valeur) {
        super(nom);
        this.valeur = valeur;
    }

    public int getValeur() {
        return valeur;
    }

    public int getPrix() {
        return valeur * 10;
    }

    public String toString() {
        return nom + " [collection] (" + getPrix() + " $)";
    }
}
