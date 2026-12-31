package model;

/**
 * Piece är en abstrakt klass för alla mysterier i spelet.
 * Varje mysterium måste implementera activate()-metoden som definierar
 * vilken effekt mysteriet har när en spelare landar på det.
 *
 * @author John Ryding
 */
public abstract class Piece {

    /**
     * Aktiverar mysteriets effekt på spelplanen.
     * Varje subklass implementerar sin egen specifika effekt.
     *
     * @param grid spelplanen där mysteriet aktiveras
     * @param row rad där mysteriet ligger
     * @param col kolumn där mysteriet ligger
     * @author John Ryding
     */


    /**
     * Hämtar typen av denna bricka.
     *
     * @return BoardType som representerar denna brickas typ.
     * @author John Ryding
     */
    public abstract BoardType getType();
}
