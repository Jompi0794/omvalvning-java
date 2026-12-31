package view;

import controller.Controller;

import javax.swing.*;

/**
 * MainFrame representerar huvudfönstret för spelet.
 *
 * @author John Ryding
 */
public class MainFrame extends JFrame {

    private Controller controller;
    private MainPanel mainPanel;
    private int height;
    private int width;

    /**
     * Skapar ett nytt huvudfönster för spelet och initierar MainPanel.
     *
     * @param width fönstrets bredd
     * @param height fönstrets höjd
     * @param controller controller som hanterar spel-logiken
     * @author John Ryding
     */
    public MainFrame(int width, int height, Controller controller) {
        super("Omvälvning");
        this.controller = controller;
        this.width = width;
        this.height = height;

        this.setSize(width, height);
        this.setLocation(230, 150);
        this.setResizable(false);

        this.mainPanel = new MainPanel(width, height, this, controller);
        this.setContentPane(mainPanel);

        this.setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    /**
     * Hämtar MainPanel som innehåller spelplan och toppanel.
     *
     * @return mainPanel som visas i fönstret
     * @author John Ryding
     */
    public MainPanel getMainPanel() {
        return mainPanel;
    }
}
