package fr.univ_amu.m1info.othello_game.model.move;

public class IllegalMoveException extends Exception {
    public IllegalMoveException(String message) {
        super(message);
    }
}
