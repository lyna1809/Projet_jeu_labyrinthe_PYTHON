package fr.univ_amu.m1info.othello_game.model.actors.pieces;

import java.util.Objects;

import fr.univ_amu.m1info.othello_game.model.actors.player.PlayerColor;
import fr.univ_amu.m1info.othello_game.model.board.Position;

/**
 * Classe représentant un pion dans le jeu d'Othello
 */
public class Pawn {
    private final Position position;
    private PlayerColor color;

    /**
     * Constructeur pour créer un pion
     * @param position la position du pion sur le plateau
     * @param color la couleur du pion
     */
    public Pawn(Position position, PlayerColor color) {
        this.position = Objects.requireNonNull(position, "position ne peut pas être null");
        this.color = Objects.requireNonNull(color, "color ne peut pas être null");
    }

    /**
     * Retourne la position du pion
     */
    public Position getPosition() {
        return position;
    }

    /**
     * Retourne la coordonnée X du pion
     */
    public int getX() {
        return position.getX();
    }

    /**
     * Retourne la coordonnée Y du pion
     */
    public int getY() {
        return position.getY();
    }

    /**
     * Retourne la couleur du pion
     */
    public PlayerColor getColor() {
        return color;
    }

    /**
     * Modifie la couleur du pion
     */
    public void setColor(PlayerColor color) {
        this.color = Objects.requireNonNull(color, "color ne peut pas être null");
    }

    /**
     * Retourne le pion (change sa couleur)
     */
    public void flip() {
        if (this.color == PlayerColor.BLACK) {
            this.color = PlayerColor.WHITE;
        } else {
            this.color = PlayerColor.BLACK;
        }
    }

    /**
     * Indique si le pion se trouve à la position donnée
     */
    public boolean isAt(Position other) {
        return this.position.equals(other);
    }

    /**
     * Indique si le pion se trouve aux coordonnées spécifiées
     */
    public boolean isAt(int x, int y) {
        return this.position.getX() == x && this.position.getY() == y;
    }

    @Override
    public String toString() {
        return "Pawn{" +
                "position=" + position +
                ", color=" + color +
                '}';
    }
}
