import java.util.ArrayList;

public class Inventaire {
    private int dollars;
    private ArrayList<Objet> objets;

    public Inventaire(int dollarsDepart) {
        this.dollars = dollarsDepart;
        this.objets = new ArrayList<Objet>();
    }

    public void ajouter(Objet objet) {
        objets.add(objet);
    }

    public boolean retirer(Objet objet) {
        return objets.remove(objet);
    }

    public void ajouterDollars(int montant) {
        dollars = dollars + montant;
    }

    public boolean payer(int montant) {
        if (montant > dollars) {
            return false;
        }
        dollars = dollars - montant;
        return true;
    }

    public Voiture getVoiture() {
        for (int i = 0; i < objets.size(); i++) {
            if (objets.get(i) instanceof Voiture) {
                return (Voiture) objets.get(i);
            }
        }
        return null;
    }

    public int getDollars() {
        return dollars;
    }

    public ArrayList<Objet> getObjets() {
        return objets;
    }
}
