// Le joueur dirige deux personnages qui partagent le même inventaire
public class Joueur {
    // Argent de départ de chaque personnage (l'inventaire étant partagé, on additionne les deux)
    public static final int ARGENT_DEPART_PAR_PERSO = 250;

    private Personnage[] personnages;
    private int indexActif; // 0 = premier personnage, 1 = second
    private Inventaire inventaire;

    public Joueur() {
        personnages = new Personnage[2];
        personnages[0] = new Personnage("Gahfif", 100);
        personnages[1] = new Personnage("Lucia", 100);
        indexActif = 0;
        // au début : 250 $ par personnage, soit 500 $, et aucun objet
        inventaire = new Inventaire(ARGENT_DEPART_PAR_PERSO * 2);
    }

    // On ne peut passer à l'autre personnage que s'il est encore en vie
    public boolean changerPersonnage() {
        int autre = 1 - indexActif;
        if (!personnages[autre].estVivant()) {
            System.out.println(personnages[autre].getNom() + " est mort(e), impossible de changer.");
            return false;
        }
        indexActif = autre;
        System.out.println("Vous contrôlez maintenant " + getActif().getNom() + ".");
        return true;
    }

    // Sécurité : si le personnage actif est mort, on passe automatiquement à l'autre
    public void verifierActifVivant() {
        if (!getActif().estVivant() && !aPerdu()) {
            System.out.println(getActif().getNom() + " est hors combat, " + personnages[1 - indexActif].getNom() + " prend le relais.");
            indexActif = 1 - indexActif;
        }
    }

    // Renvoie le personnage mort, ou null si les deux sont vivants
    public Personnage getPersonnageMort() {
        for (int i = 0; i < 2; i++) {
            if (!personnages[i].estVivant()) {
                return personnages[i];
            }
        }
        return null;
    }

    // Le plus haut niveau des deux personnages : il sert à régler la difficulté des ennemis
    public int getNiveauMax() {
        return Math.max(personnages[0].getNiveau(), personnages[1].getNiveau());
    }

    public Personnage getActif() {
        return personnages[indexActif];
    }

    public Personnage[] getPersonnages() {
        return personnages;
    }

    public Inventaire getInventaire() {
        return inventaire;
    }

    // La partie est perdue quand les deux personnages sont morts
    public boolean aPerdu() {
        return !personnages[0].estVivant() && !personnages[1].estVivant();
    }
}
