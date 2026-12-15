import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Client {
    private Joueur joueur;
    private Scanner clavier;

    public Client(Joueur joueur, Scanner clavier) {
        this.joueur = joueur;
        this.clavier = clavier;
    }

    public void connecter(String hote, int port) {
        Socket socket = null;
        try {
            System.out.println("Connexion à " + hote + "...");
            socket = new Socket(hote, port);
            BufferedReader entree = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter sortie = new PrintWriter(socket.getOutputStream(), true);

            Personnage perso = joueur.getActif();
            sortie.println(perso.getNom() + ";" + perso.getAttaque() + ";" + perso.getDefense() + ";" + perso.getVie());

            lireMessages(entree, sortie);
        } catch (IOException e) {
            System.out.println("Impossible de se connecter à " + hote + " (port " + port + ").");
            System.out.println("Vérifiez l'adresse IP et que l'autre joueur a bien hébergé une partie.");
        } finally {
            fermer(socket);
        }
    }

    private void lireMessages(BufferedReader entree, PrintWriter sortie) throws IOException {
        boolean fini = false;
        while (!fini) {
            String message = entree.readLine();
            if (message == null) {
                System.out.println("La connexion avec le serveur a été perdue.");
                fini = true;
            } else if (message.equals("TON_TOUR")) {
                System.out.print("C'est votre tour ! Appuyez sur Entrée pour tirer...");
                if (clavier.hasNextLine()) {
                    clavier.nextLine();
                }
                sortie.println("ATTAQUE");
            } else if (message.startsWith("FIN ")) {
                System.out.println("\n=== " + message.substring(4) + " remporte le duel ! ===");
                fini = true;
            } else {
                System.out.println(message);
            }
        }
    }

    private void fermer(Socket socket) {
        if (socket == null) {
            return;
        }
        try {
            socket.close();
        } catch (IOException e) {
        }
    }
}
