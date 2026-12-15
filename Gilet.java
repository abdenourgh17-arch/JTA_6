public class Gilet extends Objet {
    private int protection;

    public Gilet(String nom, int protection) {
        super(nom);
        this.protection = protection;
    }

    public int getProtection() {
        return protection;
    }

    public int getPrix() {
        return protection * 10;
    }

    public String toString() {
        return nom + " [protection +" + protection + "] (" + getPrix() + " $)";
    }
}
