public class Policier extends Ennemi {
    public Policier(int niveau) {
        super("Policier", 50, 12, 6, 30, 30);
        appliquerNiveau(niveau);
    }
}
