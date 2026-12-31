package model;

/**
 * AdditivaMetoder representerar mysteriet "Additiva Metoder".
 * När detta mysterium aktiveras lägger det ut spelarens brickor
 * upp, ner, vänster och höger med mysteriet som bricka i mitten.
 *
 * @author John Ryding
 */
public class AdditivaMetoderPiece extends Mystery {

    /**
     * Aktiverar Additiva Metoder-mysteriet på den angivna rutan.
     *
     * @param grid spelplanen där mysteriet aktiveras
     * @param row rad där mysteriet ligger
     * @param col kolumn där mysteriet ligger
     * @author John Ryding
     */
    @Override
    public void activate(Grid grid, int row, int col) {
        grid.additivaMetoder(row, col);
    }

    /**
     *
     * @return Boardtype.ADDITIVAMETODER
     * @author John Ryding
     */
    public BoardType getType(){
        return BoardType.ADDITIVAMETODER;
    }
}
