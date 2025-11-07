package fr.univ_amu.m1info.othello_game.controller.cli;

import fr.univ_amu.m1info.othello_game.model.actors.player.HumanPlayer;
import fr.univ_amu.m1info.othello_game.model.actors.player.Player;
import fr.univ_amu.m1info.othello_game.model.board.Board;
import fr.univ_amu.m1info.othello_game.model.board.BoardImpl;
import fr.univ_amu.m1info.othello_game.model.board.Position;
import fr.univ_amu.m1info.othello_game.model.game.GameManager;

import static fr.univ_amu.m1info.othello_game.model.actors.player.PlayerColor.BLACK;
import static fr.univ_amu.m1info.othello_game.model.actors.player.PlayerColor.WHITE;

public class MainOthelloCLI {
    public static void main(String[] args) {
        // Crée un plateau
        Board board = new BoardImpl();
        board.resetBoard();

        // Crée deux joueurs
        Player player1 = new HumanPlayer("Alice", BLACK);
        Player player2 = new HumanPlayer("Bob", WHITE);

        // Crée le GameManager avec le plateau et les joueurs
        GameManager gameManager = new GameManager(board, player1, player2);


        board.applyMove(player1, new Position(2, 3));
        board.applyMove(player2, new Position(2, 4));
        board.applyMove(player1, new Position(3, 5));
        board.applyMove(player2, new Position(2, 2));
        board.applyMove(player1, new Position(5, 4));
        board.applyMove(player2, new Position(4, 5));

        //affiche le plateau
        OthelloCLI cli = new OthelloCLI(gameManager);
        cli.printBoard();
    }
}

