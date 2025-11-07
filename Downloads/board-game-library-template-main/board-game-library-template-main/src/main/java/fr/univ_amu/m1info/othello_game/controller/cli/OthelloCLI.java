package fr.univ_amu.m1info.othello_game.controller.cli;

import java.util.Scanner;

import fr.univ_amu.m1info.othello_game.model.actors.pieces.Pawn;
import fr.univ_amu.m1info.othello_game.model.actors.player.Player;
import fr.univ_amu.m1info.othello_game.model.actors.player.PlayerColor;
import fr.univ_amu.m1info.othello_game.model.board.Board;
import fr.univ_amu.m1info.othello_game.model.board.Position;
import fr.univ_amu.m1info.othello_game.model.game.GameManager;

/**
 * Contrôleur CLI pour jouer à Othello en mode texte.
 * NB: Cette classe a besoin des méthodes de logique de jeu qui seront implémentées dans GameEngine.
 */
public class OthelloCLI {

    private final GameManager gameManager;
    private final Scanner scanner = new Scanner(System.in);

    public OthelloCLI(GameManager gameManager) {
        this.gameManager = gameManager;
    }

    /**
     * Lance la partie (à compléter avec GameEngine)
     */
    public void start() {
        // TODO: Implémenter la logique de jeu avec GameEngine
        // - gameManager.startGame()
        // - Boucle de jeu avec tour par tour
        // - Affichage du plateau
        // - Gestion des coups
        System.out.println("🎮 Othello CLI - À implémenter avec GameEngine");
    }

    /**
     * Demande le coup au joueur
     */
    private Position askMove() {
        System.out.print("Entrez la position (x y): ");
        try {
            int x = scanner.nextInt();
            int y = scanner.nextInt();
            return new Position(x, y);
        } catch (Exception e) {
            System.err.println("Position invalide");
            return null;
        }
    }

    /**
     * Affiche le plateau en mode texte
     */
    public void printBoard() {
        Board board = gameManager.getBoard();
        int size = 8;

        System.out.print("  ");
        for (int x = 0; x < size; x++) {
            System.out.print(x + " ");
        }
        System.out.println();

        // Affiche les lignes
        for (int x = 0; x < size; x++) {
            System.out.print(x + " ");
            for (int y = 0; y < size; y++) {
                Position pos = new Position(x, y);
                Pawn pawn = board.getPawnAt(pos);

                if (pawn == null) {
                    System.out.print(". "); // case vide
                } else {
                    // Symbole en fonction de la couleur
                    char symbol = (pawn.getColor() == PlayerColor.BLACK) ? 'B' : 'W';
                    System.out.print(symbol + " ");
                }
            }
            System.out.println();
        }

    }
}
