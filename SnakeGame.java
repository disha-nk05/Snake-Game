import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.*;

public class SnakeGame extends JPanel implements ActionListener {
    private class Tile {
        int x, y;
        Tile(int x, int y) { this.x = x; this.y = y; }
    }

    int boardWidth, boardHeight, tileSize = 25;
    Tile snakeHead;
    ArrayList<Tile> snakeBody = new ArrayList<>();
    Tile food;
    Random random = new Random();
    Timer gameLoop;
    int velocityX = 0, velocityY = 1;
    boolean gameOver = false, paused = false;

    JButton pauseBtn = new JButton("Pause");
    JButton resumeBtn = new JButton("Resume");

    public SnakeGame(int boardWidth, int boardHeight) {
        this.boardWidth = boardWidth;
        this.boardHeight = boardHeight;
        setPreferredSize(new Dimension(boardWidth, boardHeight));
        setBackground(Color.black);
        setLayout(null);

        pauseBtn.setBounds(10, 10, 80, 30);
        resumeBtn.setBounds(100, 10, 90, 30);
        styleButton(pauseBtn);
        styleButton(resumeBtn);

        add(pauseBtn);
        add(resumeBtn);

        pauseBtn.addActionListener(e -> {
            paused = true;
            requestFocusInWindow(); 
        });

        resumeBtn.addActionListener(e -> {
            paused = false;
            requestFocusInWindow(); 
        });

        snakeHead = new Tile(5, 5);
        food = new Tile(10, 10);
        placeFood();

        gameLoop = new Timer(100, this);
        gameLoop.start();

        setFocusable(true);
        requestFocusInWindow();

        addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                if (!paused) {
                    if (e.getKeyCode() == KeyEvent.VK_UP && velocityY != 1) {
                        velocityX = 0; velocityY = -1;
                    } else if (e.getKeyCode() == KeyEvent.VK_DOWN && velocityY != -1) {
                        velocityX = 0; velocityY = 1;
                    } else if (e.getKeyCode() == KeyEvent.VK_LEFT && velocityX != 1) {
                        velocityX = -1; velocityY = 0;
                    } else if (e.getKeyCode() == KeyEvent.VK_RIGHT && velocityX != -1) {
                        velocityX = 1; velocityY = 0;
                    }
                }
            }
        });
    }

    private void styleButton(JButton button) {
        button.setBackground(new Color(60, 60, 60));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);

        
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(100, 100, 100));
            }

            public void mouseExited(MouseEvent e) {
                button.setBackground(new Color(60, 60, 60));
            }
        });
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    private void draw(Graphics g) {
        for (int i = 0; i < boardWidth / tileSize; i++) {
            g.drawLine(i * tileSize, 0, i * tileSize, boardHeight);
            g.drawLine(0, i * tileSize, boardWidth, i * tileSize);
        }

        g.setColor(Color.YELLOW);
        g.fillRect(food.x * tileSize, food.y * tileSize, tileSize, tileSize);

        g.setColor(Color.GREEN);
        g.fillRect(snakeHead.x * tileSize, snakeHead.y * tileSize, tileSize, tileSize);

        for (Tile part : snakeBody) {
            g.fillRect(part.x * tileSize, part.y * tileSize, tileSize, tileSize);
        }

        g.setFont(new Font("Arial", Font.BOLD, 16));
        if (gameOver) {
            g.setColor(Color.RED);
            g.drawString("Game Over! Score: " + snakeBody.size(), 10, boardHeight - 10);
        } else {
            g.setColor(Color.WHITE);
            g.drawString("Score: " + snakeBody.size(), 10, boardHeight - 10);
        }
    }

    public void placeFood() {
        food.x = random.nextInt(boardWidth / tileSize);
        food.y = random.nextInt(boardHeight / tileSize);
    }

    public boolean collision(Tile t1, Tile t2) {
        return t1.x == t2.x && t1.y == t2.y;
    }

    public void move() {
        if (collision(snakeHead, food)) {
            snakeBody.add(new Tile(food.x, food.y));
            placeFood();
        }

        for (int i = snakeBody.size() - 1; i >= 0; i--) {
            Tile part = snakeBody.get(i);
            if (i == 0) {
                part.x = snakeHead.x;
                part.y = snakeHead.y;
            } else {
                Tile prev = snakeBody.get(i - 1);
                part.x = prev.x;
                part.y = prev.y;
            }
        }

        snakeHead.x += velocityX;
        snakeHead.y += velocityY;

        for (Tile part : snakeBody) {
            if (collision(snakeHead, part)) gameOver = true;
        }

        if (snakeHead.x < 0 || snakeHead.x >= boardWidth / tileSize ||
            snakeHead.y < 0 || snakeHead.y >= boardHeight / tileSize) {
            gameOver = true;
        }
    }

    public void actionPerformed(ActionEvent e) {
        if (!paused && !gameOver) move();
        repaint();
        if (gameOver) {
            gameLoop.stop();
            int option = JOptionPane.showConfirmDialog(this, "Game Over!\nScore: " + snakeBody.size() + "\nRestart?", "Game Over", JOptionPane.YES_NO_OPTION);
            if (option == JOptionPane.YES_OPTION) restartGame();
            else System.exit(0);
        }
    }

    public void restartGame() {
        snakeHead = new Tile(5, 5);
        snakeBody.clear();
        velocityX = 0; velocityY = 1;
        gameOver = false; paused = false;
        placeFood();
        gameLoop.start();
        requestFocusInWindow();
        repaint();
    }
}
