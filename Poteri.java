public interface Poteri {
    int costoPotere();
    String getNomePotere();
    void usaPotere(Player proprietario, Player avversario, GameController controller);
}
