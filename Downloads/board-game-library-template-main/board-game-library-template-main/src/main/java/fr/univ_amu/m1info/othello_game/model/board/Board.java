package fr.univ_amu.m1info.othello_game.model.board;

import java.util.List;

import fr.univ_amu.m1info.othello_game.model.actors.pieces.Pawn;
import fr.univ_amu.m1info.othello_game.model.actors.player.Player;

/**
* Interface représentant un plateau d'Othello
*/
public interface Board {
    boolean isValidMove(Player player, Position pos);
    List<Position> getPossibleMoves(Player player);
    void applyMove(Player player, Position pos);
    boolean isFull();
    int countPawns(Player player);
    Pawn getPawnAt(Position pos);
    Cell getCellAt(Position pos);
    void resetBoard();
}