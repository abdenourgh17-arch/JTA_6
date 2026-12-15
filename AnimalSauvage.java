// Animal sauvage : peu résistant mais il mord fort
public class AnimalSauvage extends Ennemi {
    public AnimalSauvage(int niveau) {
        // nom, vie, attaque, défense, xp donnée, argent donné
        super("Chien errant", 40, 16, 2, 25, 15);
        // On renforce les stats selon le niveau (l'argent, lui, ne change pas)
        appliquerNiveau(niveau);
    }
}
