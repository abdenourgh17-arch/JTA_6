import java.util.ArrayList;

// La boutique vend des armes, des gilets, des médicaments et des voitures.
// Elle rachète aussi les objets de collection.
public class Boutique {
    private ArrayList<Objet> catalogue;

    public Boutique() {
        catalogue = new ArrayList<Objet>();
        catalogue.add(new Arme("Pistolet", 5));
        catalogue.add(new Arme("Fusil à pompe", 12));
        catalogue.add(new Gilet("Gilet léger", 3));
        catalogue.add(new Gilet("Gilet pare-balles", 8));
        catalogue.add(new Medicament("Bandage", 10));
        catalogue.add(new Medicament("Trousse de soins", 25));
        catalogue.add(new Voiture("Scooter", 6));
        catalogue.add(new Voiture("Voiture de sport", 20));
    }

    // L'achat échoue si l'objet n'est pas vendu ici ou si le joueur n'a pas assez d'argent
    public boolean acheter(Joueur joueur, Objet objet) {
        if (!catalogue.contains(objet)) {
            return false;
        }
        if (!joueur.getInventaire().payer(objet.getPrix())) {
            return false;
        }
        joueur.getInventaire().ajouter(objet);
        return true;
    }

    // On ne peut vendre que des objets de collection qu'on possède vraiment
    public boolean vendre(Joueur joueur, ObjetCollection objet) {
        if (!joueur.getInventaire().retirer(objet)) {
            return false;
        }
        joueur.getInventaire().ajouterDollars(objet.getPrix());
        return true;
    }

    public ArrayList<Objet> getCatalogue() {
        return catalogue;
    }
}
