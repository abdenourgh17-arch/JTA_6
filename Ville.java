import java.util.Random;

public class Ville {
    private Random hasard;
    private String[] nomsLieux = {"le port", "le centre-ville", "les docks", "la plage", "le quartier chinois", "la zone industrielle"};

    public Ville() {
        hasard = new Random();
    }

    public Lieu genererLieu(int niveau) {
        Lieu lieu = new Lieu(nomsLieux[hasard.nextInt(nomsLieux.length)]);

        int nbEnnemis = 1 + hasard.nextInt(3);
        for (int i = 0; i < nbEnnemis; i++) {
            lieu.ajouterEnnemi(ennemiAuHasard(niveau));
        }

        int nbObjets = hasard.nextInt(3);
        for (int i = 0; i < nbObjets; i++) {
            lieu.ajouterObjetCache(objetAuHasard());
        }

        if (hasard.nextInt(3) == 0) {
            lieu.setVoiture(new Voiture("Berline abandonnée", 8));
        }
        return lieu;
    }

    private Ennemi ennemiAuHasard(int niveau) {
        int tirage = hasard.nextInt(3);
        if (tirage == 0) {
            return new GangRival(niveau);
        } else if (tirage == 1) {
            return new Policier(niveau);
        } else {
            return new AnimalSauvage(niveau);
        }
    }

    private Objet objetAuHasard() {
        int tirage = hasard.nextInt(4);
        if (tirage == 0) {
            return new Arme("Revolver", 7);
        } else if (tirage == 1) {
            return new Gilet("Vieux gilet", 3);
        } else if (tirage == 2) {
            return new Medicament("Bandage", 10);
        } else {
            return new ObjetCollection("Montre en or", 6);
        }
    }
}
