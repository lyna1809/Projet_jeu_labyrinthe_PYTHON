package fr.univ_amu.m1info.othello_game.model.board;

import fr.univ_amu.m1info.othello_game.model.actors.pieces.Pawn;

public class Cell {
    private Pawn pawn;

    public Pawn getPawn() {
        return pawn;
    }

    public void setPawn(Pawn pawn) {
        this.pawn = pawn;
    }

    public boolean hasPawn() {
        return pawn != null;
    }
}