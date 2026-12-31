package controller;

import model.Grid;
import view.MainFrame;

/**
 * Controller fungerar som kopplingen mellan Grid och MainFrame.
 * Den använder sig både av spelplanen som ritas ut och den planen som har all spellogik.
 * Sen kopllar den samma båda för att skapa spelet.
 * @author John Ryding
 */
public class Controller {

    private Grid grid;
    private MainFrame mainFrame;

    /**
     * Skapar en Controller och initierar spelplanen samt huvudfönstret.
     *
     * @author John Ryding
     */
    public Controller() {
        grid = new Grid();
        this.mainFrame = new MainFrame(800, 500, this);
    }

    /**
     * Hämtar spelplanen.
     *
     * @return grid‑objektet som representerar spelplanen
     * @author John Ryding
     */
    public Grid getGrid() {
        return grid;
    }

    /**
     * Startar ett nytt spel.
     *
     * @author John Ryding
     */
    public void newGame() {
        grid.createGrid();
        mainFrame.getMainPanel().refreshAfterNewGame();
    }
}
