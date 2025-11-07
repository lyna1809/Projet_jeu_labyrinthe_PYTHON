package fr.univ_amu.m1info.othello_game.model.board;

import java.util.ArrayList;
import java.util.List;

import fr.univ_amu.m1info.othello_game.model.actors.pieces.Pawn;
import fr.univ_amu.m1info.othello_game.model.actors.player.Player;
import fr.univ_amu.m1info.othello_game.model.actors.player.PlayerColor;

/**
 * Classe BoardImpl - représente le plateau du jeu Othello
 */
public class BoardImpl implements Board {

    private static final int SIZE = 8;
    private Cell[][] grid;

    /**
     * Constructeur : initialise un plateau vide avec la configuration de départ.
     */
    public BoardImpl() {
        grid = new Cell[SIZE][SIZE];
        
        // Initialise toutes les cellules
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                grid[i][j] = new Cell();
            }
        }
        
        // Configuration de départ d'Othello
        grid[3][3].setPawn(new Pawn(new Position(3, 3), PlayerColor.WHITE));
        grid[4][4].setPawn(new Pawn(new Position(4, 4), PlayerColor.WHITE));
        grid[3][4].setPawn(new Pawn(new Position(3, 4), PlayerColor.BLACK));
        grid[4][3].setPawn(new Pawn(new Position(4, 3), PlayerColor.BLACK));
    }

    /**
     * Vérifie si un coup est valide pour un joueur donné.
     */
    @Override
    public boolean isValidMove(Player player, Position pos) {
        int x = pos.getX();
        int y = pos.getY();
        
        if (!Position.isValid(x, y) || grid[y][x].hasPawn()) {
            return false; // la case n'est pas vide ou en dehors du plateau
        }

        PlayerColor playerColor = player.getColor();
        PlayerColor opponentColor = (playerColor == PlayerColor.BLACK) ? PlayerColor.WHITE : PlayerColor.BLACK;

        // directions à explorer
        int[] directions = {-1, 0, 1};

        for (int dx : directions) {
            for (int dy : directions) {
                if (dx == 0 && dy == 0) continue;

                int i = x + dx;
                int j = y + dy;
                boolean hasOpponentBetween = false;

                while (Position.isValid(i, j) && grid[j][i].hasPawn() && grid[j][i].getPawn().getColor() == opponentColor) {
                    i += dx;
                    j += dy;
                    hasOpponentBetween = true;
                }

                if (hasOpponentBetween && Position.isValid(i, j) && grid[j][i].hasPawn() && grid[j][i].getPawn().getColor() == playerColor) {
                    return true; // il y a au moins une direction valide
                }
            }
        }
        return false;
    }

    /**
     * Applique un coup (pose le pion et retourne les pions adverses si nécessaire).
     */
    @Override
    public void applyMove(Player player, Position pos) {
        int x = pos.getX();
        int y = pos.getY();

        if (!isValidMove(player, pos)) {
            throw new IllegalArgumentException("Coup invalide : " + pos);
        }

        grid[y][x].setPawn(new Pawn(pos, player.getColor())); // place le nouveau pion
        flipCapturedPawns(player, x, y);
    }

    /**
     * Retourne les pions capturés suite à un coup.
     */
    private void flipCapturedPawns(Player player, int x, int y) {
        PlayerColor playerColor = player.getColor();
        PlayerColor opponentColor = (playerColor == PlayerColor.BLACK) ? PlayerColor.WHITE : PlayerColor.BLACK;

        int[] directions = {-1, 0, 1};

        for (int dx : directions) {
            for (int dy : directions) {
                if (dx == 0 && dy == 0) continue;

                List<Pawn> captured = new ArrayList<>();
                int i = x + dx;
                int j = y + dy;

                while (Position.isValid(i, j) && grid[j][i].hasPawn() && grid[j][i].getPawn().getColor() == opponentColor) {
                    captured.add(grid[j][i].getPawn());
                    i += dx;
                    j += dy;
                }

                if (Position.isValid(i, j) && grid[j][i].hasPawn() && grid[j][i].getPawn().getColor() == playerColor) {
                    // retourne les pions capturés
                    for (Pawn p : captured) {
                        p.flip();
                    }
                }
            }
        }
    }

    /**
     * Retourne la liste de tous les coups possibles pour un joueur donné.
     */
    @Override
    public List<Position> getPossibleMoves(Player player) {
        List<Position> moves = new ArrayList<>();
        for (int y = 0; y < SIZE; y++) {
            for (int x = 0; x < SIZE; x++) {
                if (isValidMove(player, new Position(x, y))) {
                    moves.add(new Position(x, y));
                }
            }
        }
        return moves;
    }

    /**
     * Vérifie si le plateau est plein.
     */
    @Override
    public boolean isFull() {
        for (int y = 0; y < SIZE; y++) {
            for (int x = 0; x < SIZE; x++) {
                if (!grid[y][x].hasPawn()) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Compte le nombre de pions d'un joueur sur le plateau.
     */
    @Override
    public int countPawns(Player player) {
        int count = 0;
        PlayerColor playerColor = player.getColor();
        
        for (int y = 0; y < SIZE; y++) {
            for (int x = 0; x < SIZE; x++) {
                if (grid[y][x].hasPawn() && grid[y][x].getPawn().getColor() == playerColor) {
                    count++;
                }
            }
        }
        return count;
    }

    /**
     * Récupère le pion à une position donnée.
     */
    @Override
    public Pawn getPawnAt(Position pos) {
        int x = pos.getX();
        int y = pos.getY();
        
        if (!Position.isValid(x, y)) {
            return null;
        }
        
        return grid[y][x].getPawn();
    }

    /**
     * Récupère la cellule à une position donnée.
     */
    @Override
    public Cell getCellAt(Position pos) {
        int x = pos.getX();
        int y = pos.getY();
        
        if (!Position.isValid(x, y)) {
            return null;
        }
        
        return grid[y][x];
    }

    /**
     * Remet le plateau à zéro avec la configuration de départ.
     */
    @Override
    public void resetBoard() {
        // Vide toutes les cellules
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                grid[i][j].setPawn(null);
            }
        }
        
        // Remet la configuration de départ
        grid[3][3].setPawn(new Pawn(new Position(3, 3), PlayerColor.WHITE));
        grid[4][4].setPawn(new Pawn(new Position(4, 4), PlayerColor.WHITE));
        grid[3][4].setPawn(new Pawn(new Position(3, 4), PlayerColor.BLACK));
        grid[4][3].setPawn(new Pawn(new Position(4, 3), PlayerColor.BLACK));
    }
}
