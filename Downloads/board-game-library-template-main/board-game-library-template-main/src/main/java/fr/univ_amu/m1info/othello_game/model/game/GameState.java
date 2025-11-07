package fr.univ_amu.m1info.othello_game.model.game;

import java.util.List;

import fr.univ_amu.m1info.othello_game.model.actors.player.Player;
import fr.univ_amu.m1info.othello_game.model.board.Board;
import fr.univ_amu.m1info.othello_game.model.move.Move;

/**
 * Interface pour lire l'état d'une partie de jeu d'Othello.
 * Respecte le principe d'Interface Segregation en exposant uniquement
 * les opérations de lecture nécessaires à la logique du jeu et à la vue.
 */
public interface GameState {
    
    /**
     * Retourne le plateau de jeu
     * @return le plateau de jeu
     */
    Board getBoard();
    
    /**
     * Retourne les deux joueurs de la partie
     * @return un tableau contenant les deux joueurs
     */
    Player[] getPlayers();
    
    /**
     * Retourne un joueur spécifique
     * @param index l'index du joueur (0 ou 1)
     * @return le joueur à l'index donné
     */
    Player getPlayer(int index);
    
    /**
     * Retourne la liste de tous les coups joués
     * @return la liste des coups (immuable)
     */
    List<Move> getMoves();
    
    /**
     * Retourne le dernier coup joué
     * @return le dernier coup joué, ou null si aucun coup n'a été joué
     */
    Move getLastMove();
    
    /**
     * Retourne le nombre total de coups joués
     * @return le nombre de coups joués
     */
    int getMoveCount();
}
