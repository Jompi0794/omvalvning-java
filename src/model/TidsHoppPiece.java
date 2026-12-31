package model;

/**
 * TidsHoppPiece representerar mysteriet "Tidshopp".
 * När detta mysterium aktiveras får den aktuella spelaren en extratur.
 *
 * @author John Ryding
 */
public class TidsHoppPiece extends Mystery {

    /**
     * Aktiverar Tidshopp-mysteriet på den angivna rutan.
     * Effekten innebär att den aktuella spelaren får en extratur.
     *
     * @param grid spelplanen där mysteriet aktiveras
     * @param row rad där mysteriet ligger
     * @param col kolumn där mysteriet ligger
     * @author John Ryding
     */
    @Override
    public void activate(Grid grid, int row, int col) {
        grid.tidshopp();
    }

    /**
     *
     * @return BoardType.TIDSHOPP
     * @author John Ryding
     */
    public BoardType getType(){
        return BoardType.TIDSHOPP;
    }
}
