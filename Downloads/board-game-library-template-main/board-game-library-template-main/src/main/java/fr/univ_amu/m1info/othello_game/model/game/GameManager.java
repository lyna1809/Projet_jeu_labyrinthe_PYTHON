package fr.univ_amu.m1info.othello_game.model.game;

import java.util.ArrayList;
import java.util.List;

import fr.univ_amu.m1info.othello_game.model.actors.player.Player;
import fr.univ_amu.m1info.othello_game.model.board.Board;
import fr.univ_amu.m1info.othello_game.model.move.Move;

/**
 * Classe GameManager qui contient les éléments d'une partie en cours
 * et gère la logique de la partie.
 * 
 * Implémente Game (et donc GameState par héritage) pour gérer l'état du jeu.
 * 
 * NB : Cette classe délègue les opérations complexes à d'autres classes :
 * - MoveValidator pour la validation des coups
 * - Board pour la logique du plateau
 * 
 * À terme, une classe GameEngine orchestrera les opérations selon la logique de jeu.
 */
public class GameManager implements Game {
    
    /**
     * Le plateau de jeu
     */
    private Board board;
    
    /**
     * Les deux joueurs de la partie
     */
    private Player[] players;
    
    /**
     * La liste des coups joués
     */
    private List<Move> moves;
    
    /**
     * Constructeur de la classe GameManager
     * @param board le plateau de jeu
     * @param player1 le premier joueur
     * @param player2 le deuxième joueur
     */
    public GameManager(Board board, Player player1, Player player2) {
        this.board = board;
        this.players = new Player[2];
        this.players[0] = player1;
        this.players[1] = player2;
        this.moves = new ArrayList<>();
    }
    
    /**
     * Getter pour le plateau de jeu
     * @return le plateau de jeu
     */
    @Override
    public Board getBoard() {
        return board;
    }
    
    /**
     * Setter pour le plateau de jeu
     * @param board le nouveau plateau de jeu
     */
    @Override
    public void setBoard(Board board) {
        this.board = board;
    }
    
    /**
     * Getter pour les joueurs
     * @return le tableau des joueurs
     */
    @Override
    public Player[] getPlayers() {
        return players;
    }
    
    /**
     * Getter pour un joueur spécifique
     * @param index l'index du joueur (0 ou 1)
     * @return le joueur à l'index donné
     */
    @Override
    public Player getPlayer(int index) {
        if (index < 0 || index >= players.length) {
            throw new IndexOutOfBoundsException("Index invalide pour le joueur: " + index);
        }
        return players[index];
    }
    
    /**
     * Setter pour les joueurs
     * @param player1 le premier joueur
     * @param player2 le deuxième joueur
     */
    @Override
    public void setPlayers(Player player1, Player player2) {
        this.players[0] = player1;
        this.players[1] = player2;
    }
    
    /**
     * Getter pour la liste des coups
     * @return la liste des coups
     */
    @Override
    public List<Move> getMoves() {
        return moves;
    }
    
    /**
     * Setter pour la liste des coups
     * @param moves la nouvelle liste des coups
     */
    @Override
    public void setMoves(List<Move> moves) {
        this.moves = moves;
    }
    
    /**
     * Ajoute un coup à la liste des coups
     * @param move le coup à ajouter
     */
    @Override
    public void addMove(Move move) {
        this.moves.add(move);
    }
    
    /**
     * Récupère le dernier coup joué
     * @return le dernier coup joué, ou null si aucun coup n'a été joué
     */
    @Override
    public Move getLastMove() {
        if (moves.isEmpty()) {
            return null;
        }
        return moves.get(moves.size() - 1);
    }
    
    /**
     * Récupère le nombre total de coups joués
     * @return le nombre de coups joués
     */
    @Override
    public int getMoveCount() {
        return moves.size();
    }
}
