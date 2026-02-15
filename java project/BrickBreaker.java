import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class Ball {
    int x, y, diameter, xDir, yDir;
    public Ball(int x, int y, int diameter) {
        this.x = x; this.y = y; this.diameter = diameter;
        this.xDir = -1; this.yDir = -2;
    }
    public void move(Rectangle paddle, Brick[][] bricks, GamePanel panel) {
        x += xDir;
        y += yDir;

        // Bounce off walls
        if (x < 0 || x > 480) xDir = -xDir;
        if (y < 0) yDir = -yDir;

        // Bounce off paddle
        if (new Rectangle(x, y, diameter, diameter).intersects(paddle)) {
            yDir = -yDir;
        }

        // Bounce off bricks
        for (int i = 0; i < bricks.length; i++) {
            for (int j = 0; j < bricks[0].length; j++) {
                Brick b = bricks[i][j];
                if (!b.isDestroyed() && new Rectangle(x, y, diameter, diameter).intersects(b.getRect())) {
                    b.setDestroyed(true);
                    yDir = -yDir;
                    panel.score += 10; // add points
                }
            }
        }

        // Game Over if ball falls below paddle
        if (y > 500) {
            panel.gameOver = true;
        }
    }
}

class Paddle {
    int x, y, width, height;
    public Paddle(int x, int y, int width, int height) {
        this.x = x; this.y = y; this.width = width; this.height = height;
    }
    public void move(int dir) {
        x += dir;
        if (x < 0) x = 0;
        if (x > 400) x = 400;
    }
    public Rectangle getRect() {
        return new Rectangle(x, y, width, height);
    }
}

class Brick {
    int x, y, width, height;
    boolean destroyed;
    public Brick(int x, int y, int width, int height) {
        this.x = x; this.y = y; this.width = width; this.height = height;
        this.destroyed = false;
    }
    public Rectangle getRect() {
        return new Rectangle(x, y, width, height);
    }
    public boolean isDestroyed() { return destroyed; }
    public void setDestroyed(boolean d) { destroyed = d; }
}

class GamePanel extends JPanel implements KeyListener, ActionListener {
    Timer timer;
    Ball ball;
    Paddle paddle;
    Brick[][] bricks;
    int score;
    boolean gameOver;

    public GamePanel() {
        ball = new Ball(250, 350, 20);
        paddle = new Paddle(200, 400, 100, 10);
        bricks = new Brick[5][8];
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 8; j++) {
                bricks[i][j] = new Brick(j*60+10, i*30+50, 50, 20);
            }
        }
        score = 0;
        gameOver = false;
        addKeyListener(this);
        setFocusable(true);
        timer = new Timer(10, this);
        timer.start();
    }

    public void paint(Graphics g) {
        super.paint(g);
        g.setColor(Color.black);
        g.fillRect(0, 0, 500, 500);

        // Ball
        g.setColor(Color.red);
        g.fillOval(ball.x, ball.y, ball.diameter, ball.diameter);

        // Paddle
        g.setColor(Color.green);
        g.fillRect(paddle.x, paddle.y, paddle.width, paddle.height);

        // Bricks
        g.setColor(Color.yellow);
        for (int i = 0; i < bricks.length; i++) {
            for (int j = 0; j < bricks[0].length; j++) {
                if (!bricks[i][j].isDestroyed()) {
                    g.fillRect(bricks[i][j].x, bricks[i][j].y, bricks[i][j].width, bricks[i][j].height);
                }
            }
        }

        // Score display
        g.setColor(Color.white);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 20, 30);

        // Game Over message
        if (gameOver) {
            g.setColor(Color.red);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("GAME OVER", 150, 250);
            timer.stop();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            ball.move(paddle.getRect(), bricks, this);
        }
        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) paddle.move(-20);
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) paddle.move(20);
    }
    @Override public void keyReleased(KeyEvent e) {}
    @Override public void keyTyped(KeyEvent e) {}
}

public class BrickBreaker extends JFrame {
    public BrickBreaker() {
        setTitle("Brick Breaker Game");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        add(new GamePanel());
        setVisible(true);
    }
    public static void main(String[] args) {
        new BrickBreaker();
    }
}
