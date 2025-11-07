package fr.univ_amu.m1info.othello_game.model.game;

import java.util.List;

import fr.univ_amu.m1info.othello_game.model.actors.player.Player;
import fr.univ_amu.m1info.othello_game.model.board.Board;
import fr.univ_amu.m1info.othello_game.model.move.Move;

/**
 * Interface pour gérer et modifier l'état interne d'une partie de jeu d'Othello.
 * Respecte le principe d'Interface Segregation en exposant uniquement les opérations
 * de gestion/modification pour un usage interne (GameEngine, GameLogic).
 * 
 * Extends GameState pour hériter des opérations de lecture.
 * 
 * NB: À terme, cette interface ne devrait être utilisée que par la logique de jeu,
 * jamais par les clients externes (qui utiliseront GameState).
 */
public interface Game extends GameState {
    
    /**
     * Modifie le plateau de jeu
     * @param board le nouveau plateau de jeu
     */
    void setBoard(Board board);
    
    /**
     * Modifie les joueurs de la partie
     * @param player1 le premier joueur
     * @param player2 le deuxième joueur
     */
    void setPlayers(Player player1, Player player2);
    
    /**
     * Modifie la liste des coups
     * @param moves la nouvelle liste des coups
     */
    void setMoves(List<Move> moves);
    
    /**
     * Ajoute un coup à la liste des coups.
     * Utilisé uniquement par GameEngine/GameLogic.
     * @param move le coup à ajouter
     */
    void addMove(Move move);
}
