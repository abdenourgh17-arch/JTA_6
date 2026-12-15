public class AnimalSauvage extends Ennemi {
    public AnimalSauvage(int niveau) {
        super("Chien errant", 40, 16, 2, 25, 15);
        appliquerNiveau(niveau);
    }
}
