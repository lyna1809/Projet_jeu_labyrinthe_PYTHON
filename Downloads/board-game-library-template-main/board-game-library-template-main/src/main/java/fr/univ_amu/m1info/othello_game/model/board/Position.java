package fr.univ_amu.m1info.othello_game.model.board;

/**
 * Classe représentant une position sur le plateau d'Othello
 */
public class Position {
    private int x; // colonne 
    private int y; // ligne 

    public static final int MIN_COORDINATE = 0;
    public static final int MAX_COORDINATE = 7;

    public Position(int x, int y) {
        if (!isValid(x, y)) {
            throw new IllegalArgumentException(
                "Coordonnées invalides: x=" + x + ", y=" + y + 
                ". Les coordonnées doivent être entre " + MIN_COORDINATE + 
                " et " + MAX_COORDINATE
            );
        }
        this.x = x;
        this.y = y;
    }

    // Getters
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    // méthodes de validation
    public static boolean isValid(int x, int y) {
        return x >= MIN_COORDINATE && x <= MAX_COORDINATE && 
               y >= MIN_COORDINATE && y <= MAX_COORDINATE;
    }
   
}