import java.util.Scanner;

public class Game {
    private final Board board;
    private final Player player1;
    private final Player player2;

    public Game(Player p1, Player p2) {
        board = new Board();
        player1 = p1;
        player2 = p2;
    }

    public void start() {
        try (Scanner sc = new Scanner(System.in)) {
            Player current = player1;
            
            while (true) {
                board.printBoard();
                System.out.println(current.getName() + "'s turn. Enter row and column (0-2): ");
                int row = sc.nextInt();
                int col = sc.nextInt();
                
                if (!board.placeMark(row, col, current.getMark())) {
                    System.out.println("Invalid move, try again!");
                    continue;
                }
                
                if (board.checkWin(current.getMark())) {
                    board.printBoard();
                    System.out.println(current.getName() + " wins!");
                    break;
                }
                
                if (board.isFull()) {
                    board.printBoard();
                    System.out.println("It's a draw!");
                    break;
                }
                
                current = (current == player1) ? player2 : player1;
            }
        }
    }
}

