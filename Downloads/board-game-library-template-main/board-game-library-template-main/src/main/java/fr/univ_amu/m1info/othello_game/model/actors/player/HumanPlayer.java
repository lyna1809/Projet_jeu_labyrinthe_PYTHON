package fr.univ_amu.m1info.othello_game.model.actors.player;

/**
 * Classe représentant un joueur humain dans le jeu d'Othello
 */
public class HumanPlayer implements Player {
    private String name;
    private PlayerColor color;
    private int score;

    /**
     * Constructeur pour créer un joueur humain
     * @param name le nom du joueur
     * @param color la couleur du joueur
     */
    public HumanPlayer(String name, PlayerColor color) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("No player name was provided.");
        }
        if (color == null) {
            throw new IllegalArgumentException("No player color was provided.");
        }
        this.name = name;
        this.color = color;
        this.score = 2;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public PlayerColor getColor() {
        return color;
    }

    @Override
    public int getScore() {
        return score;
    }

    @Override
    public void addPoints(int points) {
        if (points < 0) throw new IllegalArgumentException("Negative points are not allowed.");
        this.score += points;
    }

    @Override
    public void resetScore() {
        this.score = 2;
    }

    @Override
    public String toString() {
        return "HumanPlayer{" +
                "name='" + name + '\'' +
                ", color=" + color +
                ", score=" + score +
                '}';
    }
}
