public abstract class Ennemi implements Combattant {
    public static final int BONUS_VIE_POURCENT = 20;
    public static final int BONUS_ATTAQUE = 3;
    public static final int BONUS_DEFENSE = 2;
    public static final int BONUS_XP = 10;
    public static final int SOINS_MAX = 3;
    public static final int SOIN_POURCENT = 30;
    public static final int SEUIL_SOIN_POURCENT = 30;

    protected String nom;
    protected int vie;
    protected int vieMax;
    protected int attaque;
    protected int defense;
    protected int xpDonnee;
    protected int argentDonne;
    protected int niveau;
    protected int nbSoins;

    public Ennemi(String nom, int vie, int attaque, int defense, int xpDonnee, int argentDonne) {
        this.nom = nom;
        this.vie = vie;
        this.vieMax = vie;
        this.attaque = attaque;
        this.defense = defense;
        this.xpDonnee = xpDonnee;
        this.argentDonne = argentDonne;
        this.niveau = 1;
        this.nbSoins = 0;
    }

    protected void appliquerNiveau(int niveau) {
        if (niveau < 1) {
            niveau = 1;
        }
        this.niveau = niveau;
        int bonus = niveau - 1;

        vie = vie + vie * BONUS_VIE_POURCENT * bonus / 100;
        vieMax = vie;
        attaque = attaque + BONUS_ATTAQUE * bonus;
        defense = defense + BONUS_DEFENSE * bonus;
        xpDonnee = xpDonnee + BONUS_XP * bonus;

        nbSoins = Math.min(bonus, SOINS_MAX);

        nom = nom + " (niv. " + niveau + ")";
    }

    public boolean doitSeSoigner() {
        return nbSoins > 0 && vie * 100 < vieMax * SEUIL_SOIN_POURCENT;
    }

    public int seSoigner() {
        int avant = vie;
        vie = vie + vieMax * SOIN_POURCENT / 100;
        if (vie > vieMax) {
            vie = vieMax;
        }
        nbSoins--;
        return vie - avant;
    }

    public String getNom() {
        return nom;
    }

    public int getAttaque() {
        return attaque;
    }

    public int getDefense() {
        return defense;
    }

    public void subirDegats(int degats) {
        vie = vie - degats;
        if (vie < 0) {
            vie = 0;
        }
    }

    public boolean estVivant() {
        return vie > 0;
    }

    public int getVie() {
        return vie;
    }

    public int getVieMax() {
        return vieMax;
    }

    public int getNiveau() {
        return niveau;
    }

    public int getNbSoins() {
        return nbSoins;
    }

    public int getXpDonnee() {
        return xpDonnee;
    }

    public int getArgentDonne() {
        return argentDonne;
    }

    public String toString() {
        return nom + " (vie " + vie + "/" + vieMax + ", attaque " + attaque + ", défense " + defense
                + ", soins " + nbSoins + ")";
    }
}
