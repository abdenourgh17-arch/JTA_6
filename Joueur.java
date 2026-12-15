public class Joueur {
    public static final int ARGENT_DEPART_PAR_PERSO = 250;

    private Personnage[] personnages;
    private int indexActif;
    private Inventaire inventaire;

    public Joueur() {
        personnages = new Personnage[2];
        personnages[0] = new Personnage("Gahfif", 100);
        personnages[1] = new Personnage("Lucia", 100);
        indexActif = 0;
        inventaire = new Inventaire(ARGENT_DEPART_PAR_PERSO * 2);
    }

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

    public void verifierActifVivant() {
        if (!getActif().estVivant() && !aPerdu()) {
            System.out.println(getActif().getNom() + " est hors combat, " + personnages[1 - indexActif].getNom() + " prend le relais.");
            indexActif = 1 - indexActif;
        }
    }

    public Personnage getPersonnageMort() {
        for (int i = 0; i < 2; i++) {
            if (!personnages[i].estVivant()) {
                return personnages[i];
            }
        }
        return null;
    }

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

    public boolean aPerdu() {
        return !personnages[0].estVivant() && !personnages[1].estVivant();
    }
}
