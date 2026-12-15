import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Combat {
    private Joueur joueur;
    private Ennemi ennemi;
    private Scanner clavier;
    private Random hasard;

    public Combat(Joueur joueur, Ennemi ennemi, Scanner clavier) {
        this.joueur = joueur;
        this.ennemi = ennemi;
        this.clavier = clavier;
        this.hasard = new Random();
    }

    public static int calculerDegats(int att, int def) {
        return Math.max(1, att - def / 2);
    }

    public boolean lancer() {
        joueur.verifierActifVivant();
        System.out.println("\n>>> " + ennemi.getNom() + " vous barre la route !");
        System.out.println("    Niveau " + ennemi.getNiveau() + ", " + ennemi.getVie() + " PV, "
                + ennemi.getNbSoins() + " soin(s) en réserve.");

        while (ennemi.estVivant() && !joueur.aPerdu()) {
            afficherSituation();
            int choix = MainJTA.lireEntier(clavier);

            boolean actionFaite;
            if (choix == 1) {
                actionFaite = tirer();
            } else if (choix == 2) {
                actionFaite = seSoigner();
            } else if (choix == 3) {
                actionFaite = joueur.changerPersonnage();
            } else {
                System.out.println("Choix invalide, vous hésitez et perdez votre tour !");
                actionFaite = true;
            }

            if (actionFaite && ennemi.estVivant()) {
                tourEnnemi();
            }
        }

        if (ennemi.estVivant()) {
            return false;
        }
        donnerRecompenses();
        return true;
    }

    private void afficherSituation() {
        Personnage actif = joueur.getActif();
        System.out.println("\n" + actif.getNom() + " : " + actif.getVie() + "/" + actif.getVieMax() + " PV"
                + "   |   " + ennemi.getNom() + " : " + ennemi.getVie() + "/" + ennemi.getVieMax() + " PV");
        System.out.println("1. Tirer   2. Se soigner   3. Changer de personnage");
        System.out.print("Que faites-vous ? ");
    }

    private boolean tirer() {
        Personnage actif = joueur.getActif();
        int degats = calculerDegats(actif.getAttaque(), ennemi.getDefense());
        ennemi.subirDegats(degats);
        System.out.println("PAN ! " + actif.getNom() + " touche " + ennemi.getNom() + " : -" + degats + " PV");
        return true;
    }

    private boolean seSoigner() {
        ArrayList<Medicament> medicaments = new ArrayList<Medicament>();
        for (int i = 0; i < joueur.getInventaire().getObjets().size(); i++) {
            Objet objet = joueur.getInventaire().getObjets().get(i);
            if (objet instanceof Medicament) {
                medicaments.add((Medicament) objet);
            }
        }
        if (medicaments.isEmpty()) {
            System.out.println("Vous n'avez aucun médicament !");
            return false;
        }

        for (int i = 0; i < medicaments.size(); i++) {
            System.out.println((i + 1) + ". " + medicaments.get(i));
        }
        System.out.print("Quel médicament (0 = annuler) ? ");
        int numero = MainJTA.lireEntier(clavier);
        if (numero < 1 || numero > medicaments.size()) {
            return false;
        }

        Medicament choisi = medicaments.get(numero - 1);
        joueur.getActif().soigner(choisi);
        joueur.getInventaire().retirer(choisi);
        System.out.println(joueur.getActif().getNom() + " utilise " + choisi.getNom()
                + " et remonte à " + joueur.getActif().getVie() + " PV.");
        return true;
    }

    private void tourEnnemi() {
        if (ennemi.doitSeSoigner()) {
            int recupere = ennemi.seSoigner();
            System.out.println("Le " + ennemi.getNom() + " avale un médicament et récupère " + recupere + " PV !");
        } else {
            attaqueEnnemi();
        }
    }

    private void attaqueEnnemi() {
        Personnage actif = joueur.getActif();
        if (hasard.nextInt(100) < 20) {
            System.out.println(ennemi.getNom() + " attaque... et rate ! " + actif.getNom() + " esquive.");
            return;
        }

        int degats = calculerDegats(ennemi.getAttaque(), actif.getDefense());
        actif.subirDegats(degats);
        System.out.println(ennemi.getNom() + " frappe " + actif.getNom() + " : -" + degats + " PV");

        if (!actif.estVivant()) {
            System.out.println(actif.getNom() + " est hors combat !");
            if (!joueur.aPerdu()) {
                joueur.changerPersonnage();
            }
        }
    }

    private void donnerRecompenses() {
        System.out.println("\n" + ennemi.getNom() + " est K.O. !");
        System.out.println("Vous gagnez " + ennemi.getXpDonnee() + " xp et " + ennemi.getArgentDonne() + " $.");
        joueur.getActif().gagnerXp(ennemi.getXpDonnee());
        joueur.getInventaire().ajouterDollars(ennemi.getArgentDonne());

        if (hasard.nextInt(100) < 40) {
            Objet butin = objetAuHasard();
            joueur.getInventaire().ajouter(butin);
            System.out.println("En fouillant, vous trouvez : " + butin);
        }
    }

    private Objet objetAuHasard() {
        int tirage = hasard.nextInt(4);
        if (tirage == 0) {
            return new Arme("Couteau à cran", 4);
        } else if (tirage == 1) {
            return new Gilet("Veste renforcée", 4);
        } else if (tirage == 2) {
            return new Voiture("Vieille camionnette", 4);
        } else {
            return new ObjetCollection("Chaîne en or", 8);
        }
    }
}
