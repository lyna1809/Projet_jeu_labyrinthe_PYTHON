package fr.univ_amu.m1info.othello_game.model.move;

import fr.univ_amu.m1info.othello_game.model.actors.player.Player;
import fr.univ_amu.m1info.othello_game.model.board.Position;

/**
 * Classe représentant un coup dans le jeu d'Othello
 */
public class Move {
    // Attributs
    private Position position;
    private Player player;

    // Constructeur
    public Move(Position position, Player player) {
        if (position == null) {
            throw new IllegalArgumentException("La position ne peut pas être null");
        }
        if (player == null) {
            throw new IllegalArgumentException("Le joueur ne peut pas être null");
        }
        this.position = position;
        this.player = player;
    }

    // Getters
    public Position getPosition() {
        return position;
    }

    public Player getPlayer() {
        return player;
    }

    // Méthode toString pour debug/affichage
    @Override
    public String toString() {
        return "Move{" +
                "position=" + position +
                ", player=" + player +
                '}';
    }
}