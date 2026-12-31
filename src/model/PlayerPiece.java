package model;

/**
 * PlayerPiece representerar en spelbricka på spelplanen.
 *
 * @author John Ryding
 */
public class PlayerPiece extends Piece {
    private BoardType playerType;

    /**
     * Skapar en ny PlayerPiece med angiven speltyp.
     *
     * @param playerType
     * @author John Ryding
     */
    public PlayerPiece(BoardType playerType){
        this.playerType = playerType;
    }

    /**
     * Hämtar typen av denna bricka.
     *
     * @return playerType som denna bricka representerar
     * @author John Ryding
     */
    @Override
    public BoardType getType() {
        return playerType;
    }
}
