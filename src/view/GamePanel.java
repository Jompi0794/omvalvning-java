package view;

import model.BoardType;
import model.Grid;

import javax.swing.*;
import java.awt.*;

/**
 * GamePanel representerar själva spelplanen i GUI:t.
 * Rutnät av knappar skapas för 8x8 med en actionlistner som gör att det går att placera sina brickor på spelplanen.
 *
 * @author John Ryding
 */
public class GamePanel extends JPanel {

    private int rows;
    private int cols;
    private JButton[][] grid;
    private Grid gridLogic;
    private MainPanel mainPanel;

    /**
     * Skapar ett GamePanel-objekt som bygger upp spelplanens knapprutnät.
     *
     * @param rows antal rader i spelplanen
     * @param cols antal kolumner i spelplanen
     * @param mainPanel referens till MainPanel för GUI-uppdateringar
     * @param gridLogic spelplanens logik
     * @author John Ryding
     */
    public GamePanel(int rows, int cols, MainPanel mainPanel, Grid gridLogic) {
        this.mainPanel = mainPanel;
        this.rows = rows;
        this.cols = cols;
        this.gridLogic = gridLogic;
        this.grid = new JButton[rows][cols];

        GridLayout layout = new GridLayout(rows, cols);
        setPreferredSize(new Dimension(cols, rows));
        setLayout(layout);

        createGrid();
        updateGrid();
    }

    /**
     * Skapar knapparna som utgör spelplanens synliga rutnät.
     *
     * @return en 2D-array av JButton som representerar spelplanen
     * @author John Ryding
     */
    public JButton[][] createGrid() {
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {

                JButton button = new JButton();
                button.setFocusPainted(false);
                button.setOpaque(true);
                button.setBorderPainted(true);
                button.setBorder(BorderFactory.createLineBorder(Color.white));

                int r = row;
                int c = col;

                button.addActionListener(e -> buttonpressed(r, c));
                grid[row][col] = button;
                add(button);
            }
        }
        return grid;
    }

    /**
     * Hanterar ett knapptryck på spelplanen.
     *
     * @param row rad som trycktes
     * @param col kolumn som trycktes
     * @author John Ryding
     */
    public void buttonpressed(int row, int col) {
        if (!gridLogic.isValidMove(row, col)) {
            JOptionPane.showMessageDialog(this, "Ogiltigt drag");
            return;
        }

        gridLogic.makeMove(row, col);

        updateGrid();
        mainPanel.updateScoreFromGrid();
        mainPanel.updateTurnFromGrid();

        if (gridLogic.isGridFull() || gridLogic.isMysteryTaken()) {
            mainPanel.showEndGameMessage();
        }
    }

    /**
     * Uppdaterar spelplanens synliga utseende baserat på Grid-logiken.
     * Varje ruta får en färg beroende på BoardType.
     *
     * @author John Ryding
     */
    public void updateGrid() {
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                BoardType type = gridLogic.getType(row, col);

                switch (type) {
                    case PLAYER1 -> grid[row][col].setBackground(Color.GREEN);
                    case PLAYER2 -> grid[row][col].setBackground(Color.RED);
                    case TIDSHOPP, NARCISSUS, ADDITIVAMETODER ->
                            grid[row][col].setBackground(Color.ORANGE);
                    case EMPTY -> {
                        boolean dark = (row + col) % 2 == 0;
                        if (dark) {
                            grid[row][col].setBackground(Color.BLACK);
                        } else {
                            grid[row][col].setBackground(Color.WHITE);
                        }

                    }
                }
            }
        }
    }
}
