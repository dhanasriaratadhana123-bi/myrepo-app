import java.util.*;

public class SnakeGame {
    private static final int WIDTH = 20;
    private static final int HEIGHT = 10;
    private static final char SNAKE = 'O';
    private static final char FOOD = '*';
    private static final char EMPTY = ' ';

    private final Deque<int[]> snake;
    private int[] food;
    private String direction;
    private  final Random random;

    public SnakeGame() {
        snake = new LinkedList<>();
        snake.add(new int[]{HEIGHT/2, WIDTH/2}); // start in middle
        direction = "RIGHT";
        random = new Random();
        placeFood();
    }

    private void placeFood() {
        int r, c;
        do {
            r = random.nextInt(HEIGHT);
            c = random.nextInt(WIDTH);
        } while (isSnake(r, c));
        food = new int[]{r, c};
    }

    private boolean isSnake(int r, int c) {
        for (int[] s : snake) {
            if (s[0] == r && s[1] == c) return true;
        }
        return false;
    }

    public void changeDirection(String dir) {
        direction = dir;
    }

    public boolean move() {
        int[] head = snake.peekFirst();
        int r = head[0], c = head[1];

        switch (direction) {
            case "UP": r--; break;
            case "DOWN": r++; break;
            case "LEFT": c--; break;
            case "RIGHT": c++; break;
        }

        // check collision
        if (r < 0 || r >= HEIGHT || c < 0 || c >= WIDTH || isSnake(r, c)) {
            return false; // game over
        }

        snake.addFirst(new int[]{r, c});

        // check food
        if (r == food[0] && c == food[1]) {
            placeFood(); // grow snake
        } else {
            snake.removeLast(); // move forward
        }

        return true;
    }

    public void printBoard() {
        for (int i = 0; i < HEIGHT; i++) {
            for (int j = 0; j < WIDTH; j++) {
                if (isSnake(i, j)) System.out.print(SNAKE);
                else if (i == food[0] && j == food[1]) System.out.print(FOOD);
                else System.out.print(EMPTY);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        SnakeGame game = new SnakeGame();
        Scanner sc = new Scanner(System.in);

        while (true) {
            game.printBoard();
            System.out.println("Enter direction (UP/DOWN/LEFT/RIGHT): ");
            String dir = sc.nextLine().toUpperCase();
            if (!dir.isEmpty()) game.changeDirection(dir);

            if (!game.move()) {
                System.out.println("Game Over!");
                break;
            }
            Thread. sleep(500); // slow down
        }
    }
}
