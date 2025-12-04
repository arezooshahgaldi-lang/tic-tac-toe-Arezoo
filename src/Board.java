public class Board {

    private char[] cells;

    public Board() {
        cells = new char[9];
        reset();  // initialize board
    }

    // Reset board to empty
    public void reset() {
        for (int i = 0; i < 9; i++) {
            cells[i] = ' ';
        }
    }

    // Print the board
    public void printBoard() {
        System.out.println();
        System.out.println(" " + cells[0] + " | " + cells[1] + " | " + cells[2]);
        System.out.println("---+---+---");
        System.out.println(" " + cells[3] + " | " + cells[4] + " | " + cells[5]);
        System.out.println("---+---+---");
        System.out.println(" " + cells[6] + " | " + cells[7] + " | " + cells[8]);
        System.out.println();
    }

    // Place X or O
    public boolean placeMark(int position, char symbol) {
        if (position < 1 || position > 9) return false;
        if (cells[position - 1] != ' ') return false;

        cells[position - 1] = symbol;
        return true;
    }

    // Check if someone won
    public boolean checkWin(char symbol) {
        int[][] winPatterns = {
                {0, 1, 2},
                {3, 4, 5},
                {6, 7, 8},
                {0, 3, 6},
                {1, 4, 7},
                {2, 5, 8},
                {0, 4, 8},
                {2, 4, 6}
        };

        for (int[] wp : winPatterns) {
            if (cells[wp[0]] == symbol &&
                    cells[wp[1]] == symbol &&
                    cells[wp[2]] == symbol)
                return true;
        }
        return false;
    }

    // Check if board is full
    public boolean isFull() {
        for (char c : cells) {
            if (c == ' ') return false;
        }
        return true;
    }
}
