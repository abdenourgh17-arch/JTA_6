public class Voiture extends Objet {
    private int vitesse;

    public Voiture(String nom, int vitesse) {
        super(nom);
        this.vitesse = vitesse;
    }

    public int getVitesse() {
        return vitesse;
    }

    public int getPrix() {
        return vitesse * 10;
    }

    public String toString() {
        return nom + " [vitesse " + vitesse + "] (" + getPrix() + " $)";
    }
}
