package fr.univ_amu.m1info.othello_game.model.actors.player;

/**
 * Interface représentant un joueur dans le jeu d'Othello
 */
public interface Player {
    
    /**
     * Retourne le nom du joueur
     * @return le nom du joueur
     */
    String getName();
    
    /**
     * Retourne la couleur du joueur
     * @return la couleur du joueur (BLACK ou WHITE)
     */
    PlayerColor getColor();
    
    /**
     * Retourne le score du joueur
     * @return le score du joueur
     */
    int getScore();
    
    /**
     * Ajoute des points au score du joueur
     * @param points le nombre de points à ajouter (doit être positif)
     */
    void addPoints(int points);
    
    /**
     * Remet le score du joueur à sa valeur initiale
     */
    void resetScore();
}
