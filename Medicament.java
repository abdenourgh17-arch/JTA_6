public class Medicament extends Objet {
    private int soin;

    public Medicament(String nom, int soin) {
        super(nom);
        this.soin = soin;
    }

    public int getSoin() {
        return soin;
    }

    public int getPrix() {
        return soin * 10;
    }

    public String toString() {
        return nom + " [soin +" + soin + "] (" + getPrix() + " $)";
    }
}
