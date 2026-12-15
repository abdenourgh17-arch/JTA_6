// Tout ce qui peut se battre : les personnages du joueur et les ennemis.
// Grâce à cette interface, un combat peut manipuler les deux de la même façon.
public interface Combattant {
    String getNom();

    int getAttaque();

    int getDefense();

    void subirDegats(int degats);

    boolean estVivant();
}
