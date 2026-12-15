import java.util.ArrayList;

public class Lieu {
    private String nom;
    private ArrayList<Ennemi> ennemis;
    private ArrayList<Objet> cache;
    private Voiture voiture;

    public Lieu(String nom) {
        this.nom = nom;
        this.ennemis = new ArrayList<Ennemi>();
        this.cache = new ArrayList<Objet>();
        this.voiture = null;
    }

    public void ajouterEnnemi(Ennemi ennemi) {
        ennemis.add(ennemi);
    }

    public void ajouterObjetCache(Objet objet) {
        cache.add(objet);
    }

    public void setVoiture(Voiture voiture) {
        this.voiture = voiture;
    }

    public String getNom() {
        return nom;
    }

    public ArrayList<Ennemi> getEnnemis() {
        return ennemis;
    }

    public ArrayList<Objet> getCache() {
        return cache;
    }

    public Voiture getVoiture() {
        return voiture;
    }
}
