package model;

/**
 * EmptyPiece representerar en tom ruta på spelplanen.
 *
 * @author John Ryding
 */
public class EmptyPiece extends Piece {
    /**
     *
     * @return BoardType.EMPTY
     * @author John Ryding
     */
    @Override
    public BoardType getType() {
        return BoardType.EMPTY;
    }
}
