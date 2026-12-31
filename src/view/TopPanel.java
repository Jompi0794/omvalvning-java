package view;

import controller.Controller;

import javax.swing.*;
import java.awt.*;

/**
 * TopPanel representerar den övre delen av spelgränssnittet.
 * Det som visas är spelare1 och spelare2 samt deras poäng och vems tur det är.
 * Finns även en knapp för New Game.
 *
 * @author John Ryding
 */
public class TopPanel extends JPanel {

    private int height;
    private int width;

    private JLabel playerName1 = new JLabel("Player 1");
    private JLabel playerName2 = new JLabel("Player 2");
    private JLabel score1 = new JLabel("Score ");
    private JLabel score2 = new JLabel("Score ");
    private JLabel turnLabel = new JLabel("Player 1's turn");
    private JButton newGame = new JButton("New Game");

    private MainPanel mainPanel;
    private Controller controller;

    /**
     * Skapar ett TopPanel-objekt som visar spelinformation och en New Game-knapp.
     *
     * @param width panelens bredd
     * @param height panelens höjd
     * @param mainPanel referens till MainPanel för GUI-uppdateringar
     * @param controller controller som hanterar spellogik och nytt spel
     * @author John Ryding
     */
    public TopPanel(int width, int height, MainPanel mainPanel, Controller controller) {
        this.mainPanel = mainPanel;
        this.width = width;
        this.height = height;
        this.controller = controller;

        setLayout(new FlowLayout(FlowLayout.CENTER));

        add(newGame);
        newGame.setPreferredSize(new Dimension(100, 100));
        newGame.setBorder(BorderFactory.createEmptyBorder(20, 20, 0, 0));
        newGame.addActionListener(e -> setNewGame());

        JPanel p1Panel = new JPanel();
        p1Panel.setLayout(new BoxLayout(p1Panel, BoxLayout.Y_AXIS));
        p1Panel.add(playerName1);
        p1Panel.add(score1);
        p1Panel.add(turnLabel);

        JPanel p2Panel = new JPanel();
        p2Panel.setLayout(new BoxLayout(p2Panel, BoxLayout.Y_AXIS));
        p2Panel.add(playerName2);
        p2Panel.add(score2);

        p1Panel.setOpaque(false);
        p2Panel.setOpaque(false);
        setBackground(Color.PINK);
        this.setOpaque(true);

        playerName1.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        playerName2.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));

        p1Panel.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));
        p2Panel.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));

        add(p1Panel);
        add(p2Panel);

        playerName1.setFont(new Font("Arial", Font.BOLD, 24));
        playerName2.setFont(new Font("Arial", Font.BOLD, 24));
        score1.setFont(new Font("Arial", Font.BOLD, 24));
        score2.setFont(new Font("Arial", Font.BOLD, 24));
        turnLabel.setFont(new Font("Arial", Font.BOLD, 15));
        newGame.setFont(new Font("Arial", Font.BOLD, 10));
    }

    /**
     * Uppdaterar poängen som visas i panelen.
     *
     * @param s1 poäng för Player 1
     * @param s2 poäng för Player 2
     * @author John Ryding
     */
    public void updateScore(int s1, int s2) {
        score1.setText("Score: " + s1);
        score2.setText("Score: " + s2);
    }

    /**
     * Uppdaterar texten som visar vilken spelares tur det är.
     *
     * @param turn1 true om det är Player 1:s tur, annars false (Player 2:s tur)
     * @author John Ryding
     */
    public void updateTurn(boolean turn1) {
        if (turn1) {
            turnLabel.setText("Player 1's turn");
            turnLabel.setForeground(Color.GREEN);
        } else {
            turnLabel.setText("Player 2's turn");
            turnLabel.setForeground(Color.RED);
        }
    }

    /**
     * Anropas när spelaren trycker på New Game-knappen.
     * Startar ett nytt spel via Controller.
     *
     * @author John Ryding
     */
    public void setNewGame() {
        controller.newGame();
    }
}
