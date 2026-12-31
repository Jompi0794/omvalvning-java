package model;

/**
 * NarcissusPiece representerar mysteriet "Narcissus".
 * När detta mysterium aktiveras hoppar spelet över nästa spelares tur.
 *
 * @author John Ryding
 */
public class NarcissusPiece extends Mystery {

    /**
     * Aktiverar Narcissus-mysteriet på den angivna rutan.
     * Nästa spelares tur hoppas över.
     *
     * @param grid spelplanen där mysteriet aktiveras
     * @param row rad där mysteriet ligger
     * @param col kolumn där mysteriet ligger
     * @author John Ryding
     */
    @Override
    public void activate(Grid grid, int row, int col) {
        grid.narcissus();
    }

    /**
     *
     * @return BoardType.NARCISSUS
     * @author John Ryding
     */
    @Override
    public BoardType getType(){
        return  BoardType.NARCISSUS;
    }
}
