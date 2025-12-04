import java.util.Scanner;

public class Game {

    private Player player1;
    private Player player2;
    private Board board;

    public void start() {
        Scanner scanner = new Scanner(System.in);

        // --- Get player names ---
        String name1 = "";
        while (name1.isBlank()) {
            System.out.print("Enter name for Player 1: ");
            name1 = scanner.nextLine().trim();
        }

        String name2 = "";
        while (name2.isBlank()) {
            System.out.print("Enter name for Player 2: ");
            name2 = scanner.nextLine().trim();
        }

        player1 = new Player(name1);
        player2 = new Player(name2);

        board = new Board();

        System.out.println("\nGame started!\n");

        boolean keepPlaying = true;

        while (keepPlaying) {
            playOneRound(scanner);

            System.out.println("\nDo you want to play again? (yes/no)");
            String answer = scanner.nextLine();

            if (!answer.equalsIgnoreCase("yes")) {
                keepPlaying = false;
                System.out.println("Goodbye!");
            } else {
                board.reset();
            }
        }

        // --- Print final results ---
        System.out.println("\n----- FINAL SCORE -----");
        System.out.println(player1);
        System.out.println(player2);
    }

    private void playOneRound(Scanner scanner) {

        Player currentPlayer = player1;
        char currentSymbol = 'X';

        while (true) {

            board.printBoard();

            System.out.println("\n Turn: " + currentPlayer.getName() + " (" + currentSymbol + ")");
            System.out.print("Choose a cell (1-9): ");

            int move;

            try {
                move = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Please enter a number between 1 and 9!");
                continue;
            }

            if (!board.placeMark(move, currentSymbol)) {
                System.out.println("Invalid move! Try again.");
                continue;
            }

            // --- Check if this player won ---
            if (board.checkWin(currentSymbol)) {
                board.printBoard();
                System.out.println("\n" + currentPlayer.getName() + " WINS!");
                currentPlayer.addWin();
                return;
            }

            // --- Check for draw ---
            if (board.isFull()) {
                board.printBoard();
                System.out.println("\nIt's a draw!");
                return;
            }

            // --- Switch player ---
            if (currentPlayer == player1) {
                currentPlayer = player2;
                currentSymbol = 'O';
            } else {
                currentPlayer = player1;
                currentSymbol = 'X';
            }
        }
    }
}
