public interface Combattant {
    String getNom();

    int getAttaque();

    int getDefense();

    void subirDegats(int degats);

    boolean estVivant();
}
