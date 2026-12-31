package view;

import controller.Controller;
import model.BoardType;
import model.Grid;

import javax.swing.*;
import java.awt.*;

/**
 * MainPanel är huvudpanelen i spelets GUI.
 * Den använder sig av både TopPanel och GamePanel och sätter samman dem.
 *
 * @author John Ryding
 */
public class MainPanel extends JPanel {

    private MainFrame mainFrame;
    private TopPanel topPanel;
    private GamePanel gamePanel;
    private int width;
    private int height;
    private Grid grid;

    /**
     * Skapar en MainPanel som innehåller både TopPanel och GamePanel.
     *
     * @param width panelens bredd
     * @param height panelens höjd
     * @param mainFrame referens till huvudfönstret
     * @param controller controller som hanterar spellogiken
     * @author John Ryding
     */
    public MainPanel(int width, int height, MainFrame mainFrame, Controller controller) {
        this.mainFrame = mainFrame;
        this.width = width;
        this.height = height;

        setLayout(new BorderLayout());

        this.grid = controller.getGrid();
        this.gamePanel = new GamePanel(8, 8, this, grid);
        this.topPanel = new TopPanel(4, 4, this, controller);

        updateScoreFromGrid();

        topPanel.setPreferredSize(new Dimension(width, (int)(height * 0.3)));
        topPanel.setBackground(Color.PINK);

        add(topPanel, BorderLayout.NORTH);
        add(gamePanel, BorderLayout.CENTER);
    }

    /**
     * Uppdaterar poängen i TopPanel baserat på Grid-logiken.
     *
     * @author John Ryding
     */
    public void updateScoreFromGrid() {
        int[] scores = grid.scoreBoard();
        topPanel.updateScore(scores[0], scores[1]);
    }

    /**
     * Uppdaterar vems tur det är i TopPanel baserat på aktuell spelare.
     *
     * @author John Ryding
     */
    public void updateTurnFromGrid() {
        boolean turn1 = grid.getCurrentPlayer() == BoardType.PLAYER1;
        topPanel.updateTurn(turn1);
    }

    /**
     * Uppdaterar GUI efter att ett nytt spel startats.
     * Återställer poäng, tur och spelplanens färger.
     *
     * @author John Ryding
     */
    public void refreshAfterNewGame() {
        updateScoreFromGrid();
        updateTurnFromGrid();
        gamePanel.updateGrid();
    }

    /**
     * Visar ett popup-meddelande när spelet är slut.
     * Meddelandet visar vinnaren eller om det blev oavgjort.
     *
     * @author John Ryding
     */
    public void showEndGameMessage() {
        int[] score = grid.scoreBoard();
        int p1 = score[0];
        int p2 = score[1];

        String message;

        if (p1 > p2) {
            message = "Spelet är slut!\nVinnare: Player 1\npoäng: " + p1;
        } else if (p1 < p2) {
            message = "Spelet är slut!\nVinnare: Player 2\npoäng: " + p2;
        } else {
            message = "Det blev oavgjort!\nPoäng: " + p1;
        }

        JOptionPane.showMessageDialog(this, message);
    }
}
