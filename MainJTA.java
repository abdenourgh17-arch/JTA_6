import java.util.ArrayList;
import java.util.Scanner;

public class MainJTA {
    private static Scanner clavier = new Scanner(System.in);
    private static Joueur joueur = new Joueur();
    private static Boutique boutique = new Boutique();
    private static Ville ville = new Ville();

    public static void main(String[] args) {
        afficherAccueil();

        boolean continuer = true;
        while (continuer && !joueur.aPerdu()) {
            afficherEtat();
            afficherMenu();
            int choix = lireEntier(clavier);

            switch (choix) {
                case 1:
                    menuBoutique();
                    break;
                case 2:
                    seDeplacer();
                    break;
                case 3:
                    menuEquipement();
                    break;
                case 4:
                    joueur.changerPersonnage();
                    break;
                case 5:
                    seSoigner();
                    break;
                case 6:
                    allerHopital();
                    break;
                case 7:
                    afficherInventaire();
                    break;
                case 8:
                    menuMultijoueur();
                    break;
                case 0:
                    continuer = false;
                    break;
                default:
                    System.out.println("Choix invalide.");
            }
        }

        if (joueur.aPerdu()) {
            System.out.println("\n" + nomsDesPersonnages() + " sont tombés dans les rues de Slice City...");
            System.out.println("========== GAME OVER ==========");
        } else {
            System.out.println("À bientôt dans Slice City !");
        }
    }

    public static int lireEntier(Scanner sc) {
        if (!sc.hasNextLine()) {
            return 0;
        }
        String saisie = sc.nextLine().trim();
        try {
            return Integer.parseInt(saisie);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void afficherAccueil() {
        System.out.println("==============================================");
        System.out.println("           JTA 6 - SLICE CITY");
        System.out.println("==============================================");
        System.out.println(nomsDesPersonnages() + " débarquent à Slice City avec");
        System.out.println(Joueur.ARGENT_DEPART_PAR_PERSO + " $ chacun, soit " + joueur.getInventaire().getDollars()
                + " $ en poche, et rien d'autre.");
        System.out.println("Gangs, flics, chiens errants... bonne chance !");
    }

    private static String nomsDesPersonnages() {
        return joueur.getPersonnages()[0].getNom() + " et " + joueur.getPersonnages()[1].getNom();
    }

    private static void afficherEtat() {
        Personnage actif = joueur.getActif();
        System.out.println("\n[ " + actif.getNom() + " | vie " + actif.getVie() + "/" + actif.getVieMax()
                + " | niveau " + actif.getNiveau() + " | " + joueur.getInventaire().getDollars() + " $ ]");
    }

    private static void afficherMenu() {
        System.out.println("1. Entrer dans une boutique");
        System.out.println("2. Se déplacer dans Slice City");
        System.out.println("3. S'équiper d'une arme ou d'un gilet");
        System.out.println("4. Changer de personnage");
        System.out.println("5. Se soigner");
        System.out.println("6. Aller à l'hôpital (ranimer un personnage)");
        System.out.println("7. Voir l'inventaire");
        System.out.println("8. Mode multijoueur (duel en réseau)");
        System.out.println("0. Quitter");
        System.out.print("Votre choix : ");
    }


    private static void menuBoutique() {
        boolean resterDansBoutique = true;
        while (resterDansBoutique) {
            System.out.println("\n--- Boutique de Slice City ---  (vous avez " + joueur.getInventaire().getDollars() + " $)");
            ArrayList<Objet> catalogue = boutique.getCatalogue();
            for (int i = 0; i < catalogue.size(); i++) {
                System.out.println((i + 1) + ". " + catalogue.get(i));
            }
            System.out.println("1. Acheter   2. Vendre un objet de collection   0. Sortir");
            System.out.print("Votre choix : ");
            int choix = lireEntier(clavier);

            if (choix == 1) {
                acheter();
            } else if (choix == 2) {
                vendre();
            } else if (choix == 0) {
                resterDansBoutique = false;
            } else {
                System.out.println("Choix invalide.");
            }
        }
    }

    private static void acheter() {
        ArrayList<Objet> catalogue = boutique.getCatalogue();
        System.out.print("Numéro de l'objet à acheter : ");
        int numero = lireEntier(clavier);
        if (numero < 1 || numero > catalogue.size()) {
            System.out.println("Cet objet n'existe pas.");
            return;
        }
        Objet objet = catalogue.get(numero - 1);
        if (boutique.acheter(joueur, objet)) {
            System.out.println("Vous achetez " + objet.getNom() + ".");
        } else {
            System.out.println("Pas assez d'argent pour " + objet.getNom() + " !");
        }
    }

    private static void vendre() {
        ArrayList<ObjetCollection> aVendre = new ArrayList<ObjetCollection>();
        ArrayList<Objet> objets = joueur.getInventaire().getObjets();
        for (int i = 0; i < objets.size(); i++) {
            if (objets.get(i) instanceof ObjetCollection) {
                aVendre.add((ObjetCollection) objets.get(i));
            }
        }
        if (aVendre.isEmpty()) {
            System.out.println("Vous n'avez aucun objet de collection à vendre.");
            return;
        }

        for (int i = 0; i < aVendre.size(); i++) {
            System.out.println((i + 1) + ". " + aVendre.get(i));
        }
        System.out.print("Numéro de l'objet à vendre (0 = annuler) : ");
        int numero = lireEntier(clavier);
        if (numero >= 1 && numero <= aVendre.size()) {
            ObjetCollection objet = aVendre.get(numero - 1);
            boutique.vendre(joueur, objet);
            System.out.println("Vendu ! +" + objet.getPrix() + " $");
        }
    }


    private static void seDeplacer() {
        joueur.verifierActifVivant();

        Voiture voiture = joueur.getInventaire().getVoiture();
        if (voiture == null) {
            System.out.println("\nPas de voiture : vous partez à pied.");
        } else {
            System.out.println("\nVous montez dans votre " + voiture.getNom() + ".");
        }

        int niveau = joueur.getNiveauMax();
        Lieu lieu = ville.genererLieu(niveau);
        if (niveau > 1) {
            System.out.println("Attention, les ennemis de ce quartier sont de niveau " + niveau + " !");
        }
        System.out.println("Vous arrivez dans " + lieu.getNom() + ". Il y a " + lieu.getEnnemis().size() + " ennemi(s) :");
        for (int i = 0; i < lieu.getEnnemis().size(); i++) {
            System.out.println(" - " + lieu.getEnnemis().get(i));
        }

        for (int i = 0; i < lieu.getEnnemis().size(); i++) {
            Combat combat = new Combat(joueur, lieu.getEnnemis().get(i), clavier);
            if (!combat.lancer()) {
                System.out.println("\nDéfaite...");
                return;
            }
        }

        System.out.println("\nLe coin est dégagé !");
        recupererButin(lieu);
    }

    private static void recupererButin(Lieu lieu) {
        if (lieu.getCache().isEmpty()) {
            System.out.println("La cache est vide.");
        }
        for (int i = 0; i < lieu.getCache().size(); i++) {
            Objet objet = lieu.getCache().get(i);
            joueur.getInventaire().ajouter(objet);
            System.out.println("Vous trouvez dans la cache : " + objet);
        }
        if (lieu.getVoiture() != null) {
            joueur.getInventaire().ajouter(lieu.getVoiture());
            System.out.println("Vous récupérez une voiture : " + lieu.getVoiture());
        }
    }


    private static final int PRIX_HOPITAL = 150;

    private static void seSoigner() {
        Personnage actif = joueur.getActif();
        if (actif.getVie() == actif.getVieMax()) {
            System.out.println("Vous êtes déjà en pleine forme !");
            return;
        }

        ArrayList<Medicament> medicaments = new ArrayList<Medicament>();
        ArrayList<Objet> objets = joueur.getInventaire().getObjets();
        for (int i = 0; i < objets.size(); i++) {
            if (objets.get(i) instanceof Medicament) {
                medicaments.add((Medicament) objets.get(i));
            }
        }
        if (medicaments.isEmpty()) {
            System.out.println("Vous n'avez aucun médicament. Passez à la boutique pour en acheter !");
            return;
        }

        System.out.println("\nSoigner " + actif.getNom() + " (" + actif.getVie() + "/" + actif.getVieMax() + " PV) avec :");
        for (int i = 0; i < medicaments.size(); i++) {
            System.out.println((i + 1) + ". " + medicaments.get(i));
        }
        System.out.print("Votre choix (0 = annuler) : ");
        int numero = lireEntier(clavier);
        if (numero < 1 || numero > medicaments.size()) {
            return;
        }

        Medicament choisi = medicaments.get(numero - 1);
        actif.soigner(choisi);
        joueur.getInventaire().retirer(choisi);
        System.out.println(actif.getNom() + " utilise " + choisi.getNom() + " : "
                + actif.getVie() + "/" + actif.getVieMax() + " PV.");
    }

    private static void allerHopital() {
        Personnage mort = joueur.getPersonnageMort();
        if (mort == null) {
            System.out.println("Personne n'a besoin de l'hôpital.");
            return;
        }

        System.out.println("\nL'hôpital de Slice City peut ranimer " + mort.getNom() + " pour " + PRIX_HOPITAL + " $.");
        if (!joueur.getInventaire().payer(PRIX_HOPITAL)) {
            int manque = PRIX_HOPITAL - joueur.getInventaire().getDollars();
            System.out.println("Il vous manque " + manque + " $. Revenez quand vous aurez l'argent.");
            return;
        }
        mort.ranimer(mort.getVieMax() / 2);
        System.out.println(mort.getNom() + " est de retour avec " + mort.getVie() + "/" + mort.getVieMax() + " PV !");
    }


    private static void menuEquipement() {
        ArrayList<Objet> equipables = new ArrayList<Objet>();
        ArrayList<Objet> objets = joueur.getInventaire().getObjets();
        for (int i = 0; i < objets.size(); i++) {
            if (objets.get(i) instanceof Arme || objets.get(i) instanceof Gilet) {
                equipables.add(objets.get(i));
            }
        }
        if (equipables.isEmpty()) {
            System.out.println("Vous n'avez ni arme ni gilet. Passez à la boutique !");
            return;
        }

        System.out.println("\nÉquiper " + joueur.getActif().getNom() + " avec :");
        for (int i = 0; i < equipables.size(); i++) {
            System.out.println((i + 1) + ". " + equipables.get(i));
        }
        System.out.print("Votre choix (0 = annuler) : ");
        int numero = lireEntier(clavier);
        if (numero < 1 || numero > equipables.size()) {
            return;
        }

        Objet choisi = equipables.get(numero - 1);
        joueur.getInventaire().retirer(choisi);
        Objet ancien = joueur.getActif().equiper(choisi);
        if (ancien != null) {
            joueur.getInventaire().ajouter(ancien);
            System.out.println(ancien.getNom() + " retourne dans l'inventaire.");
        }
    }

    private static void menuMultijoueur() {
        joueur.verifierActifVivant();
        if (!joueur.getActif().estVivant()) {
            System.out.println("Aucun personnage en état de se battre.");
            return;
        }

        System.out.println("\n--- Mode multijoueur ---");
        System.out.println("1. Héberger une partie");
        System.out.println("2. Rejoindre une partie");
        System.out.println("0. Retour");
        System.out.print("Votre choix : ");
        int choix = lireEntier(clavier);

        Client client = new Client(joueur, clavier);
        if (choix == 1) {
            Serveur serveur = new Serveur();
            serveur.start();
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
            }
            System.out.println("Partie hébergée sur le port " + Serveur.PORT + ". Donnez votre adresse IP à votre adversaire.");
            client.connecter("localhost", Serveur.PORT);
        } else if (choix == 2) {
            System.out.print("Adresse IP de l'hôte : ");
            String hote = clavier.hasNextLine() ? clavier.nextLine().trim() : "";
            if (hote.isEmpty()) {
                hote = "localhost";
            }
            client.connecter(hote, Serveur.PORT);
        }
    }

    private static void afficherInventaire() {
        System.out.println("\n--- Inventaire ---");
        System.out.println("Argent : " + joueur.getInventaire().getDollars() + " $");
        ArrayList<Objet> objets = joueur.getInventaire().getObjets();
        if (objets.isEmpty()) {
            System.out.println("(aucun objet)");
        }
        for (int i = 0; i < objets.size(); i++) {
            System.out.println(" - " + objets.get(i));
        }
        System.out.println("--- Personnages ---");
        for (int i = 0; i < 2; i++) {
            System.out.println(" - " + joueur.getPersonnages()[i]);
        }
    }
}
