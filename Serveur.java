import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Serveur extends Thread {
    public static final int PORT = 5000;

    private ServerSocket serveurSocket;
    private Socket[] sockets = new Socket[2];
    private BufferedReader[] entrees = new BufferedReader[2];
    private PrintWriter[] sorties = new PrintWriter[2];
    private String[] noms = new String[2];
    private int[] attaques = new int[2];
    private int[] defenses = new int[2];
    private int[] vies = new int[2];

    public Serveur() {
        setDaemon(true);
    }

    public void run() {
        try {
            serveurSocket = new ServerSocket(PORT);
            serveurSocket.setSoTimeout(120000);
            accueillirJoueur(0);
            accueillirJoueur(1);
            envoyerATous("Duel : " + noms[0] + " contre " + noms[1] + " !");
            envoyerATous(etat());
            jouerLesTours();
        } catch (IOException e) {
            System.out.println("[Serveur] Partie annulée : " + e.getMessage());
        } finally {
            fermerTout();
        }
    }

    private void accueillirJoueur(int i) throws IOException {
        sockets[i] = serveurSocket.accept();
        entrees[i] = new BufferedReader(new InputStreamReader(sockets[i].getInputStream()));
        sorties[i] = new PrintWriter(sockets[i].getOutputStream(), true);

        String ligne = entrees[i].readLine();
        if (ligne == null) {
            throw new IOException("un joueur s'est déconnecté");
        }
        String[] morceaux = ligne.split(";");
        if (morceaux.length != 4) {
            throw new IOException("message reçu incorrect : " + ligne);
        }
        try {
            noms[i] = "Joueur " + (i + 1) + " (" + morceaux[0] + ")";
            attaques[i] = Integer.parseInt(morceaux[1]);
            defenses[i] = Integer.parseInt(morceaux[2]);
            vies[i] = Integer.parseInt(morceaux[3]);
        } catch (NumberFormatException e) {
            throw new IOException("statistiques incorrectes : " + ligne);
        }

        sorties[i].println("Bienvenue " + noms[i] + " !");
        if (i == 0) {
            sorties[i].println("En attente d'un adversaire...");
        }
    }

    private void jouerLesTours() throws IOException {
        int tour = 0;
        while (vies[0] > 0 && vies[1] > 0) {
            int victime = 1 - tour;
            sorties[victime].println("C'est au tour de " + noms[tour] + "...");
            sorties[tour].println("TON_TOUR");

            String reponse = entrees[tour].readLine();
            if (reponse == null) {
                vies[tour] = 0;
                envoyerATous(noms[tour] + " a quitté la partie.");
            } else if (reponse.equals("ATTAQUE")) {
                int degats = Combat.calculerDegats(attaques[tour], defenses[victime]);
                vies[victime] = Math.max(0, vies[victime] - degats);
                envoyerATous("PAN ! " + noms[tour] + " touche " + noms[victime] + " : -" + degats + " PV");
                envoyerATous(etat());
            }
            tour = victime;
        }

        int gagnant = 0;
        if (vies[0] == 0) {
            gagnant = 1;
        }
        envoyerATous("FIN " + noms[gagnant]);
    }

    private String etat() {
        return "[ " + noms[0] + " : " + vies[0] + " PV  |  " + noms[1] + " : " + vies[1] + " PV ]";
    }

    private void envoyerATous(String message) {
        for (int i = 0; i < 2; i++) {
            if (sorties[i] != null) {
                sorties[i].println(message);
            }
        }
    }

    private void fermerTout() {
        try {
            for (int i = 0; i < 2; i++) {
                if (sockets[i] != null) {
                    sockets[i].close();
                }
            }
            if (serveurSocket != null) {
                serveurSocket.close();
            }
        } catch (IOException e) {
        }
    }
}
