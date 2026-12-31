package model;

/**
 * BoardType representerar alla möjliga typer av rutor på spelplanen.
 * Den används av Grid för att avgöra vad varje ruta innehåller.
 *
 * @author John Ryding
 */
public enum BoardType {
    EMPTY,
    PLAYER1,
    PLAYER2,
    TIDSHOPP,
    NARCISSUS,
    ADDITIVAMETODER;
}
