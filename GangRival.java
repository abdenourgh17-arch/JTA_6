import java.util.Random;

public class GangRival extends Ennemi {
    public GangRival(int niveau) {
        super("Membre du gang rival", 60, 14, 4, 40, 0);

        Random hasard = new Random();
        argentDonne = 100 + hasard.nextInt(151);

        appliquerNiveau(niveau);
    }
}
