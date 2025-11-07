package fr.univ_amu.m1info.othello_game.model.move;

import fr.univ_amu.m1info.othello_game.model.actors.player.Player;
import fr.univ_amu.m1info.othello_game.model.actors.player.PlayerColor;
import fr.univ_amu.m1info.othello_game.model.board.Board;
import fr.univ_amu.m1info.othello_game.model.board.Position;

/**
 * Classe MoveValidator qui valide les coups dans le jeu d'Othello
 */
public class MoveValidator {
    
    private final Board board;
    
    /**
     * Constructeur du validateur de coups
     * @param board le plateau de jeu à valider
     */
    public MoveValidator(Board board) {
        if (board == null) {
            throw new IllegalArgumentException("Le plateau de jeu ne peut pas être null");
        }
        this.board = board;
    }
    
    /**
     * Valide si un coup est légal pour un joueur donné
     * @param move le coup à valider
     * @param player le joueur qui joue le coup
     * @return true si le coup est valide, false sinon
     */
    public boolean isValidMove(Move move, Player player) {
        if (move == null || player == null) {
            return false;
        }
        
        // Vérifier que le joueur qui joue le coup correspond au coup
        if (!move.getPlayer().getColor().equals(player.getColor())) {
            return false;
        }
        
        // Déléguer à la validation du plateau
        return board.isValidMove(player, move.getPosition());
    }
    
    /**
     * Valide si une position est valide pour un coup
     * @param position la position à valider
     * @param player le joueur qui veut jouer
     * @return true si la position est valide pour un coup, false sinon
     */
    public boolean isValidPosition(Position position, Player player) {
        if (position == null || player == null) {
            return false;
        }
        
        return board.isValidMove(player, position);
    }
    
    /**
     * Valide si une position est libre sur le plateau
     * @param position la position à vérifier
     * @return true si la position est vide, false sinon
     */
    public boolean isPositionEmpty(Position position) {
        if (position == null) {
            return false;
        }
        
        if (!Position.isValid(position.getX(), position.getY())) {
            return false;
        }
        
        return board.getCellAt(position).getPawn() == null;
    }
    
    /**
     * Valide si une position est dans les limites du plateau
     * @param position la position à vérifier
     * @return true si la position est valide, false sinon
     */
    public boolean isPositionInBounds(Position position) {
        if (position == null) {
            return false;
        }
        
        return Position.isValid(position.getX(), position.getY());
    }
    
    /**
     * Vérifie s'il y a au moins un coup valide pour un joueur
     * @param player le joueur à vérifier
     * @return true s'il existe au moins un coup valide, false sinon
     */
    public boolean hasValidMoves(Player player) {
        if (player == null) {
            return false;
        }
        
        return !board.getPossibleMoves(player).isEmpty();
    }
    
    /**
     * Valide si un coup capture au moins un pion adverse
     * (utile pour vérifier que le coup ne fait pas que "passer")
     * @param move le coup à valider
     * @param player le joueur qui joue
     * @return true si le coup capture au least un pion, false sinon
     */
    public boolean doesMoveCaptureOpponentPawn(Move move, Player player) {
        if (move == null || player == null) {
            return false;
        }
        
        if (!isValidMove(move, player)) {
            return false;
        }
        
        Position pos = move.getPosition();
        PlayerColor playerColor = player.getColor();
        PlayerColor opponentColor = (playerColor == PlayerColor.BLACK) 
            ? PlayerColor.WHITE 
            : PlayerColor.BLACK;
        
        // Vérifier dans toutes les 8 directions
        int[] directions = {-1, 0, 1};
        
        for (int dx : directions) {
            for (int dy : directions) {
                if (dx == 0 && dy == 0) continue;
                
                // Vérifier s'il y a au moins un pion adverse à côté
                int i = pos.getX() + dx;
                int j = pos.getY() + dy;
                
                boolean hasOpponent = false;
                
                while (Position.isValid(i, j) 
                    && board.getCellAt(new Position(i, j)).hasPawn() 
                    && board.getCellAt(new Position(i, j)).getPawn().getColor() == opponentColor) {
                    
                    i += dx;
                    j += dy;
                    hasOpponent = true;
                }
                
                // S'il y a un pion allié après les pions adverses, le coup capture
                if (hasOpponent 
                    && Position.isValid(i, j) 
                    && board.getCellAt(new Position(i, j)).hasPawn() 
                    && board.getCellAt(new Position(i, j)).getPawn().getColor() == playerColor) {
                    return true;
                }
            }
        }
        
        return false;
    }
}
