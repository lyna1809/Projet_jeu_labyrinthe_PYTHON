package fr.univ_amu.m1info.othello_game.model.actors.player;

/**
 * Classe représentant un joueur IA dans le jeu d'Othello
 */
public class AIPlayer implements Player {
    private String name;
    private PlayerColor color;
    private int score;
    private int difficulty; // Niveau de difficulté de l'IA (1-10)

    /**
     * Constructeur pour créer un joueur IA
     * @param name le nom du joueur IA
     * @param color la couleur du joueur
     * @param difficulty le niveau de difficulté (1-10)
     */
    public AIPlayer(String name, PlayerColor color, int difficulty) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("No player name was provided.");
        }
        if (color == null) {
            throw new IllegalArgumentException("No player color was provided.");
        }
        if (difficulty < 1 || difficulty > 10) {
            throw new IllegalArgumentException("Difficulty must be between 1 and 10.");
        }

        this.name = name;
        this.color = color;
        this.score = 2;
        this.difficulty = difficulty;
    }

    @Override
    public String getName() {
        return name + " (IA-" + difficulty + ")";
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

    /**
     * Retourne le niveau de difficulté de l'IA
     * @return le niveau de difficulté (1-10)
     */
    public int getDifficulty() {
        return difficulty;
    }

    /**
     * Modifie le niveau de difficulté de l'IA
     * @param difficulty le nouveau niveau de difficulté (1-10)
     */
    public void setDifficulty(int difficulty) {
        if (difficulty < 1 || difficulty > 10) {
            throw new IllegalArgumentException("Difficulty must be between 1 and 10.");
        }
        this.difficulty = difficulty;
    }

    @Override
    public String toString() {
        return "AIPlayer{" +
                "name='" + name + '\'' +
                ", color=" + color +
                ", score=" + score +
                ", difficulty=" + difficulty +
                '}';
    }
}
