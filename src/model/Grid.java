package model;

import javax.swing.*;

/**
 * Grid representerar spelplanen för spelet och ansvarar även för spellogiken.
 * Det är allt från att flippa brickor, kontrollera giltiga drag, palcera mysterium mm.
 * @author John Ryding
 */
public class Grid {

    private Piece[][] grid;
    private int playerTurn = 0;
    private boolean extraTurn = false;
    private BoardType skipPlayer = null;


    /**
     * Skapar ett nytt Grid‑objekt och initierar spelplanen.
     *
     * @author John Ryding
     */
    public Grid() {
        createGrid();
    }

    /**
     * Placerar slumpmässiga mysterier på spelplanen.
     *
     * @param t1   första mysterietypen
     * @param t2   andra mysterietypen
     * @param t3   tredje mysterietypen
     * @param count antal mysterier som ska placeras
     * @author John Ryding
     */
    public void placeRandomMysteries(BoardType t1, BoardType t2, BoardType t3, int count) {
        int placed = 0;
        BoardType[] types = {t1, t2, t3};

        while (placed < count) {
            int r = (int)(Math.random() * 8);
            int c = (int)(Math.random() * 8);

            if (grid[r][c].getType() != BoardType.EMPTY){
                continue;
            }
            if (corner(r, c)){
                continue;
            }
            if (inRangeToMystery(r, c)){
                continue;
            }

            BoardType randomType = types[(int)(Math.random() * types.length)];
            switch (randomType){
                case TIDSHOPP -> grid[r][c] = new TidsHoppPiece();
                case NARCISSUS -> grid[r][c] = new NarcissusPiece();
                case ADDITIVAMETODER -> grid[r][c] = new AdditivaMetoderPiece();
            }
            placed++;
        }
    }

    /**
     * Skapar en tom spelplan och placerar ut mysterier.
     *
     * @author John Ryding
     */
    public void createGrid() {
        grid = new Piece[8][8];

        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                grid[r][c] = new EmptyPiece();
            }
        }

        placeRandomMysteries(BoardType.ADDITIVAMETODER, BoardType.NARCISSUS, BoardType.TIDSHOPP, 5);
    }

    /**
     * Kontrollerar om en ruta är ett hörn.
     *
     * @param r rad
     * @param c kolumn
     * @return true om rutan är ett hörn, annars false
     * @author John Ryding
     */
    public boolean corner(int r, int c) {
        return (r == 0 || r == 7) && (c == 0 || c == 7);
    }

    /**
     * Kontrollerar om en ruta ligger intill ett mysterium.
     *
     * @param r rad
     * @param c kolumn
     * @return true om rutan ligger bredvid ett mysterium, annars false
     * @author John Ryding
     */
    public boolean inRangeToMystery(int r, int c) {
        for (int dr = -1; dr <= 1; dr++) {      //kollar alla riktningar
            for (int dc = -1; dc <= 1; dc++) {
                if (dr == 0 && dc == 0){
                    continue;
                }

                int nr = r + dr;        //ny ruta vi kollar på
                int nc = c + dc;

                if (nr >= 0 && nr < 8 && nc >= 0 && nc < 8) {
                    BoardType type = grid[nr][nc].getType();
                    if (type == BoardType.TIDSHOPP ||
                    type == BoardType.NARCISSUS ||
                    type == BoardType.ADDITIVAMETODER) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /**
     * Hämtar den spelare som har turen (Piece).
     *
     * @return aktuell spelare (PLAYER1 eller PLAYER2)
     * @author John Ryding
     */
    public Piece getCurrentPlayerPiece() {
        if (playerTurn == 0){
            return new PlayerPiece(BoardType.PLAYER1);
        }
        else {
            return new PlayerPiece(BoardType.PLAYER2);
        }
    }

    /**
     * Hämtar den spelare som har turen (BoardType).
     *
     * @return aktuell spelare (PLAYER1 eller PLAYER2
     * @author John Ryding
     */
    public BoardType getCurrentPlayer(){
        if (playerTurn == 0){
            return BoardType.PLAYER1;
        }
        else{
            return BoardType.PLAYER2;
        }
    }

    /**
     * Ger extra tur
     *
     * @author John Ryding
     */
    public void giveExtraTurn(){
        extraTurn = true;
    }

    /**
     * Skippar spelarens nästa tur
     *
     * @author John Ryding
     */
    public void skipNextTurn(){
        skipPlayer = getCurrentPlayer();
    }

    /**
     * Håller koll på vems tur det är nästa omgång, ifall nån av mysterierna aktiveras ändras turhanteringen
     *
     * @author John Ryding
     */
    public void nextTurn(){
        if (extraTurn){
            extraTurn = false;
            return;
        }

        playerTurn = 1 - playerTurn;

        if (skipPlayer != null && skipPlayer == getCurrentPlayer()){
            skipPlayer = null;
            playerTurn = 1 - playerTurn;
        }
    }

    /**
     * @return antal rader i spelplanen
     * @author John Ryding
     */
    public int getRow() {
        return grid.length;
    }

    /**
     * @return antal kolumner i spelplanen
     * @author John Ryding
     */
    public int getCol() {
        return grid[0].length;
    }

    /**
     * Hämtar typen på en specifik ruta.
     *
     * @param row rad
     * @param col kolumn
     * @return BoardType på rutan
     * @author John Ryding
     */
    public BoardType getType(int row, int col) {
        return grid[row][col].getType();
    }


    /**
     * Kontrollerar om spelplanen är full.
     *
     * @return true om inga tomma rutor finns, annars false
     * @author John Ryding
     */
    public boolean isGridFull() {
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                if (grid[r][c].getType() == BoardType.EMPTY){
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Kontrollerar om alla mysterier är tagna.
     *
     * @return true om inga mysterier finns kvar, annars false
     * @author John Ryding
     */
    public boolean isMysteryTaken() {
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                Piece m = grid[r][c];
                if (m.getType() == BoardType.NARCISSUS ||
                        m.getType() == BoardType.TIDSHOPP ||
                        m.getType() == BoardType.ADDITIVAMETODER) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Aktiverar Tidshopp‑mysteriet och ger spelaren en extra tur.
     *
     * @author John Ryding
     */
    public void tidshopp() {
        giveExtraTurn();
    }

    /**
     * Aktiverar Narcissus‑mysteriet och hoppar över nästa spelares tur.
     *
     * @author John Ryding
     */
    public void narcissus() {
        skipNextTurn();
    }

    /**
     * Aktiverar AdditivaMetoder‑mysteriet och lägger ut brickor runt rutan.
     *
     * @param row rad där mysteriet aktiveras
     * @param col kolumn där mysteriet aktiveras
     * @author John Ryding
     */
    public void additivaMetoder(int row, int col) {
        Piece p = getCurrentPlayerPiece();

        if (row - 1 >= 0) {
            grid[row - 1][col] = new PlayerPiece(p.getType());
        }
        if (row + 1 < 8) {
            grid[row + 1][col] = new PlayerPiece(p.getType());
        }
        if (col - 1 >= 0) {
            grid[row][col - 1] = new PlayerPiece(p.getType());
        }
        if (col + 1 < 8) {
            grid[row][col + 1] = new PlayerPiece(p.getType());
        }
    }

    /**
     * @return en lista med alla 8 riktningar runt en ruta
     * @author John Ryding
     */
    public int[][] directions() {
        return new int[][]{
                {-1, -1}, {-1, 0}, {-1, 1},
                {0, -1}, {0, 1}, {1, -1},
                {1, 0},  {1, 1}
        };
    }

    /**
     * Kontrollerar om en ruta ligger inom spelplanen.
     *
     * @param row rad
     * @param col kolumn
     * @return true om rutan är inom brädet, annars false
     * @author John Ryding
     */
    public boolean isInsideGrid(int row, int col) {
        return row >= 0 && row < getRow() && col >= 0 && col < getCol();
    }

    /**
     * Kontrollerar om ett drag är giltigt.
     *
     * @param row rad
     * @param col kolumn
     * @return true om draget är giltigt, annars false
     * @author John Ryding
     */
    public boolean isValidMove(int row, int col) {
        if (grid[row][col].getType() != BoardType.EMPTY){
            return false;
        }

        if (!playerHasPlaced(getCurrentPlayer())){
            return true;
        }

        return inRangeToPiece(row, col) || inRangeToMystery(row, col);
    }

    /**
     * Kontrollerar om en riktning leder till brickor som kan flippas.
     *
     * @param row start-rad
     * @param col start-kolumn
     * @param dr  rad‑riktning
     * @param dc  kolumn‑riktning
     * @return true om flippning är möjlig, annars false
     * @author John Ryding
     */
    public boolean checkDirections(int row, int col, int dr, int dc) {
        int r = row + dr;
        int c = col + dc;

        if (!isInsideGrid(r, c)){
            return false;
        }

        BoardType first = grid[r][c].getType();

        if (first == BoardType.EMPTY || first == getCurrentPlayer()){
            return false;
        }

        r += dr;
        c += dc;

        while (isInsideGrid(r, c)) {
            BoardType type = grid[r][c].getType();

            if (type == BoardType.EMPTY){
                return false;
            }

            if (type == BoardType.TIDSHOPP ||
                type == BoardType.NARCISSUS ||
                type == BoardType.ADDITIVAMETODER){
                System.out.println("hejsan");
                return false;
            }

            if (type == getCurrentPlayer()){
                return true;
            }

            r += dr;
            c += dc;
        }
        return false;
    }

    /**
     * Flippas brickor i en viss riktning om det är möjligt.
     *
     * @param row start-rad
     * @param col start-kolumn
     * @param dr  rad‑riktning
     * @param dc  kolumn‑riktning
     * @author John Ryding
     */
    private void flipDirection(int row, int col, int dr, int dc) {
        if (!checkDirections(row, col, dr, dc)){
            System.out.println("hejhej");
            return;
        }

        int r = row + dr;
        int c = col + dc;
        BoardType currentPlayerType = getCurrentPlayer();

        while (isInsideGrid(r, c) && grid[r][c].getType() != currentPlayerType) {
            BoardType currentType = grid[r][c].getType();

            switch (currentType) {
                case TIDSHOPP -> {
                    tidshopp();
                    grid[r][c] = new PlayerPiece(currentPlayerType);
                    JOptionPane.showMessageDialog(null, "Tidshopp aktiverat!");
                }
                case NARCISSUS -> {
                    narcissus();
                    grid[r][c] = new PlayerPiece(currentPlayerType);
                    JOptionPane.showMessageDialog(null, "Narcissus aktiverat!");
                }
                case ADDITIVAMETODER -> {
                    additivaMetoder(r, c);
                    grid[r][c] = new PlayerPiece(currentPlayerType);
                    JOptionPane.showMessageDialog(null, "Additivametoder aktiverat!");
                }
                case PLAYER1, PLAYER2 -> {
                    grid[r][c] = new PlayerPiece(currentPlayerType);
                }
            }

            r += dr;
            c += dc;
        }
    }

    /**
     * Kontrollerar om en spelare redan har placerat en bricka.
     *
     * @param player spelaren som kontrolleras
     * @return true om spelaren har minst en bricka på brädet, annars false
     * @author John Ryding
     */
    public boolean playerHasPlaced(BoardType player) {
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                if (grid[r][c].getType() == player){
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Kontrollerar om en ruta ligger intill en spelares bricka.
     *
     * @param row rad
     * @param col kolumn
     * @return true om rutan ligger bredvid en bricka, annars false
     * @author John Ryding
     */
    public boolean inRangeToPiece(int row, int col) {
        for (int[] d : directions()) {
            int r = row + d[0];
            int c = col + d[1];

            if (isInsideGrid(r, c)) {
                BoardType type = grid[r][c].getType();
                if (type == BoardType.PLAYER1 || type == BoardType.PLAYER2) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Utför ett drag på spelplanen och hanterar mysterier och flippning.
     *
     * @param row rad där draget görs
     * @param col kolumn där draget görs
     * @author John Ryding
     */
    public void makeMove(int row, int col) {
        if (!isValidMove(row, col)){
            return;
        }

        Piece targetPiece = grid[row][col];
        BoardType type = targetPiece.getType();

        switch (type) {
            case TIDSHOPP, NARCISSUS, ADDITIVAMETODER -> {
                ((Mystery)targetPiece).activate(this, row, col);
            }
            default -> {}
        }

        grid[row][col] = getCurrentPlayerPiece();

        for (int[] d : directions()) {
            flipDirection(row, col, d[0], d[1]);
        }

        nextTurn();
    }

    /**
     * Räknar poängen för båda spelarna.
     *
     * @return en array där index 0 = Player 1 poäng, index 1 = Player 2 poäng
     * @author John Ryding
     */
    public int[] scoreBoard() {
        int score1 = 0;
        int score2 = 0;

        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                if (grid[row][col].getType() == BoardType.PLAYER1){
                    score1++;
                }
                if (grid[row][col].getType() == BoardType.PLAYER2){
                    score2++;
                }
            }
        }

        return new int[]{score1, score2};
    }
}
