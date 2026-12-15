import java.util.Random;

// Membre d'un gang rival : solide et bien armé, mais il rapporte gros
public class GangRival extends Ennemi {
    public GangRival(int niveau) {
        // nom, vie, attaque, défense, xp donnée, argent donné (tiré juste en dessous)
        super("Membre du gang rival", 60, 14, 4, 40, 0);

        // L'argent est aléatoire : entre 100 et 250 $ inclus.
        // nextInt(151) donne un nombre entre 0 et 150, donc on obtient 100 à 250.
        Random hasard = new Random();
        argentDonne = 100 + hasard.nextInt(151);

        // On renforce les stats selon le niveau (l'argent, lui, ne change pas)
        appliquerNiveau(niveau);
    }
}
