package model;

/**
 * Mystery är en abstrakt klass som representerar alla mysterier på spelplanen.
 *
 * @author John Ryding
 */
public abstract class Mystery extends Piece{
    /**
     * Aktiverar mysteriets effekt på spelplanen.
     *
     * @param grid spelplanen där mysteriet aktiveras
     * @param row rad där mysteriet ligger
     * @param col kolumn där mysteriet ligger
     * @author John Ryding
     */
    public abstract void activate(Grid grid, int row, int col);

}
