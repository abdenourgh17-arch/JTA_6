// Un personnage jouable (Brandon ou Maria)
public class Personnage implements Combattant {
    // Stats de base, sans arme ni gilet
    private static final int ATTAQUE_BASE = 12;
    private static final int DEFENSE_BASE = 4;

    private String nom;
    private int vie;
    private int vieMax;
    private int xp;
    private int niveau;
    private Arme arme;   // null si le personnage n'a pas d'arme
    private Gilet gilet; // null si le personnage n'a pas de gilet

    public Personnage(String nom, int vieMax) {
        this.nom = nom;
        this.vieMax = vieMax;
        this.vie = vieMax;
        this.xp = 0;
        this.niveau = 1;
        this.arme = null;
        this.gilet = null;
    }

    // Équipe une arme ou un gilet.
    // On renvoie l'ancien équipement pour pouvoir le remettre dans l'inventaire (sinon il serait perdu).
    public Objet equiper(Objet objet) {
        Objet ancien = null;
        if (objet instanceof Arme) {
            ancien = arme;
            arme = (Arme) objet;
            System.out.println(nom + " prend en main : " + objet.getNom());
        } else if (objet instanceof Gilet) {
            ancien = gilet;
            gilet = (Gilet) objet;
            System.out.println(nom + " enfile : " + objet.getNom());
        } else {
            System.out.println("On ne peut pas s'équiper de " + objet.getNom() + ".");
        }
        return ancien;
    }

    // La vie ne doit jamais dépasser la vie max
    public void soigner(Medicament medicament) {
        vie = vie + medicament.getSoin();
        if (vie > vieMax) {
            vie = vieMax;
        }
    }

    // Utilisé par l'hôpital : le personnage revient avec la vie donnée (sans dépasser vieMax)
    public void ranimer(int nouvelleVie) {
        vie = nouvelleVie;
        if (vie > vieMax) {
            vie = vieMax;
        }
        if (vie < 1) {
            vie = 1; // sinon il serait toujours mort
        }
    }

    // Un niveau de plus tous les 100 xp.
    // A chaque niveau, la vie max augmente et le personnage est soigné (récompense).
    public void gagnerXp(int points) {
        xp = xp + points;
        while (xp >= niveau * 100) {
            niveau++;
            vieMax = vieMax + 10;
            vie = vieMax;
            System.out.println("*** " + nom + " passe au niveau " + niveau + " ! ***");
        }
    }

    public String getNom() {
        return nom;
    }

    // Attaque = base + bonus de niveau (+2 par niveau) + dégâts de l'arme
    public int getAttaque() {
        int attaque = ATTAQUE_BASE + (niveau - 1) * 2;
        if (arme != null) {
            attaque = attaque + arme.getDegats();
        }
        return attaque;
    }

    // Défense = base + bonus de niveau (+1 par niveau) + protection du gilet
    public int getDefense() {
        int defense = DEFENSE_BASE + (niveau - 1);
        if (gilet != null) {
            defense = defense + gilet.getProtection();
        }
        return defense;
    }

    // La vie ne descend jamais en dessous de 0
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

    public int getXp() {
        return xp;
    }

    public int getNiveau() {
        return niveau;
    }

    public Arme getArme() {
        return arme;
    }

    public Gilet getGilet() {
        return gilet;
    }

    public String toString() {
        String texteArme = "aucune";
        if (arme != null) {
            texteArme = arme.getNom();
        }
        String texteGilet = "aucun";
        if (gilet != null) {
            texteGilet = gilet.getNom();
        }
        return nom + " - vie " + vie + "/" + vieMax + ", niveau " + niveau + " (" + xp + " xp)"
                + ", attaque " + getAttaque() + ", défense " + getDefense()
                + ", arme : " + texteArme + ", gilet : " + texteGilet;
    }
}
