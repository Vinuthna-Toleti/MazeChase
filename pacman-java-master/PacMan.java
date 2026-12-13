
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.HashSet;
import java.util.Random;
import javax.swing.*;

public class PacMan extends JPanel implements ActionListener, KeyListener {

    class Block {
        int x, y, width, height;
        Image image;

        int startX, startY;
        char direction = 'U';
        int velocityX = 0;
        int velocityY = 0;

        Block(Image image, int x, int y, int width, int height) {
            this.image = image;
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
            this.startX = x;
            this.startY = y;
        }

        void updateDirection(char direction) {
            char previousDirection = this.direction;
            this.direction = direction;
            updateVelocity();

            this.x += velocityX;
            this.y += velocityY;

            for (Block wall : walls) {
                if (collision(this, wall)) {
                    this.x -= velocityX;
                    this.y -= velocityY;
                    this.direction = previousDirection;
                    updateVelocity();
                    break;
                }
            }
        }

        void updateVelocity() {
            if (direction == 'U') {
                velocityX = 0;
                velocityY = -tileSize / 4;
            } else if (direction == 'D') {
                velocityX = 0;
                velocityY = tileSize / 4;
            } else if (direction == 'L') {
                velocityX = -tileSize / 4;
                velocityY = 0;
            } else if (direction == 'R') {
                velocityX = tileSize / 4;
                velocityY = 0;
            }
        }

        void reset() {
            x = startX;
            y = startY;
        }
    }

    private final int rowCount = 21;
    private final int columnCount = 19;
    private final int tileSize = 32;

    private final int boardWidth = columnCount * tileSize;
    private final int boardHeight = rowCount * tileSize;

    private Image wallImage;
    private Image blueGhostImage;
    private Image orangeGhostImage;
    private Image pinkGhostImage;
    private Image redGhostImage;

    private Image pacmanUpImage;
    private Image pacmanDownImage;
    private Image pacmanLeftImage;
    private Image pacmanRightImage;

    private String[] tileMap = {
        "XXXXXXXXXXXXXXXXXXX",
        "X        X        X",
        "X XX XXX X XXX XX X",
        "X                 X",
        "X XX X XXXXX X XX X",
        "X    X       X    X",
        "XXXX XXXX XXXX XXXX",
        "OOOX X       X XOOO",
        "XXXX X XXrXX X XXXX",
        "O       bpo       O",
        "XXXX X XXXXX X XXXX",
        "OOOX X       X XOOO",
        "XXXX X XXXXX X XXXX",
        "X        X        X",
        "X XX XXX X XXX XX X",
        "X  X     P     X  X",
        "XX X X XXXXX X X XX",
        "X    X   X   X    X",
        "X XXXXXX X XXXXXX X",
        "X                 X",
        "XXXXXXXXXXXXXXXXXXX"
    };

    private HashSet<Block> walls;
    private HashSet<Block> foods;
    private HashSet<Block> ghosts;

    private Block pacman;

    private Timer gameLoop;

    private char[] directions = {'U', 'D', 'L', 'R'};
    private Random random = new Random();

    private int score = 0;
    private int lives = 3;

    private boolean gameOver = false;
    private boolean gameWon = false;
    private boolean endDialogShown = false;

    private Runnable backToMenu;

    // HIGH SCORE
    private static int highScore = loadHighScore();

    private static int loadHighScore() {
        try (BufferedReader reader =
                new BufferedReader(new FileReader("highscore.txt"))) {

            String value = reader.readLine();

            if (value != null) {
                return Integer.parseInt(value);
            }

        } catch (Exception e) {
            return 0;
        }

        return 0;
    }

    private static void saveHighScore() {
        try (FileWriter writer = new FileWriter("highscore.txt")) {
            writer.write(String.valueOf(highScore));
        } catch (IOException e) {
            System.out.println("Unable to save high score.");
        }
    }

    public static int getHighScore() {
        return highScore;
    }

    // CONSTRUCTOR
    PacMan(Runnable backToMenu) {

        this.backToMenu = backToMenu;

        setPreferredSize(new Dimension(boardWidth, boardHeight));
        setBackground(Color.BLACK);

        addKeyListener(this);
        setFocusable(true);

        wallImage = new ImageIcon(
            getClass().getResource("./wall.png")).getImage();

        blueGhostImage = new ImageIcon(
            getClass().getResource("./blueGhost.png")).getImage();

        orangeGhostImage = new ImageIcon(
            getClass().getResource("./orangeGhost.png")).getImage();

        pinkGhostImage = new ImageIcon(
            getClass().getResource("./pinkGhost.png")).getImage();

        redGhostImage = new ImageIcon(
            getClass().getResource("./redGhost.png")).getImage();

        pacmanUpImage = new ImageIcon(
            getClass().getResource("./pacmanUp.png")).getImage();

        pacmanDownImage = new ImageIcon(
            getClass().getResource("./pacmanDown.png")).getImage();

        pacmanLeftImage = new ImageIcon(
            getClass().getResource("./pacmanLeft.png")).getImage();

        pacmanRightImage = new ImageIcon(
            getClass().getResource("./pacmanRight.png")).getImage();

        loadMap();
        initializeGhosts();

        gameLoop = new Timer(50, this);
        gameLoop.start();
    }

    private void initializeGhosts() {
        for (Block ghost : ghosts) {
            char newDirection =
                directions[random.nextInt(4)];

            ghost.updateDirection(newDirection);
        }
    }

    // LOAD MAP
    public void loadMap() {

        walls = new HashSet<>();
        foods = new HashSet<>();
        ghosts = new HashSet<>();

        pacman = null;

        for (int r = 0; r < rowCount; r++) {

            for (int c = 0; c < columnCount; c++) {

                String row = tileMap[r];

                char tileMapChar =
                    (c < row.length()) ? row.charAt(c) : 'X';

                int x = c * tileSize;
                int y = r * tileSize;

                if (tileMapChar == 'X') {

                    walls.add(new Block(
                        wallImage, x, y, tileSize, tileSize));

                } else if (tileMapChar == 'b') {

                    ghosts.add(new Block(
                        blueGhostImage, x, y, tileSize, tileSize));

                } else if (tileMapChar == 'o') {

                    ghosts.add(new Block(
                        orangeGhostImage, x, y, tileSize, tileSize));

                } else if (tileMapChar == 'p') {

                    ghosts.add(new Block(
                        pinkGhostImage, x, y, tileSize, tileSize));

                } else if (tileMapChar == 'r') {

                    ghosts.add(new Block(
                        redGhostImage, x, y, tileSize, tileSize));

                } else if (tileMapChar == 'P') {

                    pacman = new Block(
                        pacmanRightImage, x, y, tileSize, tileSize);

                } else if (tileMapChar == ' ') {

                    foods.add(new Block(
                        null, x + 14, y + 14, 4, 4));
                }
            }
        }

        if (pacman == null) {
            throw new IllegalStateException("Pac-Man starting position is missing from the map.");
        }
    }

    // DRAW GAME
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    public void draw(Graphics g) {

        for (Block food : foods) {
            g.setColor(Color.WHITE);
            g.fillRect(food.x, food.y, food.width, food.height);
        }

        for (Block wall : walls) {
            g.drawImage(
                wall.image, wall.x, wall.y,
                wall.width, wall.height, null);
        }

        for (Block ghost : ghosts) {
            g.drawImage(
                ghost.image, ghost.x, ghost.y,
                ghost.width, ghost.height, null);
        }

        if (pacman != null) {
            g.drawImage(
                pacman.image, pacman.x, pacman.y,
                pacman.width, pacman.height, null);
        }

        g.setFont(new Font("Arial", Font.BOLD, 17));
        g.setColor(Color.WHITE);

        g.drawString(
            "Lives: " + lives + "  Score: " + score,
            15, 25);

        g.setColor(Color.YELLOW);

        g.drawString(
            "High Score: " + highScore,
            tileSize * 10, 25);

        if (gameOver || gameWon) {
            g.setColor(new Color(0, 0, 0, 190));
            g.fillRect(0, 0, boardWidth, boardHeight);

            g.setFont(new Font("Arial", Font.BOLD, 42));
            g.setColor(gameWon ? Color.GREEN : Color.RED);

            String message = gameWon ? "YOU WIN!" : "GAME OVER";

            FontMetrics fm = g.getFontMetrics();
            int textX = (boardWidth - fm.stringWidth(message)) / 2;

            g.drawString(message, textX, boardHeight / 2 - 30);

            g.setFont(new Font("Arial", Font.BOLD, 22));
            g.setColor(Color.WHITE);

            String finalScore = "Final Score: " + score;
            int scoreX =
                (boardWidth - g.getFontMetrics().stringWidth(finalScore)) / 2;

            g.drawString(finalScore, scoreX, boardHeight / 2 + 20);
        }
    }

    // MOVE PAC-MAN AND GHOSTS
    public void move() {

        if (gameOver || gameWon) {
            return;
        }

        pacman.x += pacman.velocityX;
        pacman.y += pacman.velocityY;

        // WALL COLLISION
        for (Block wall : walls) {
            if (collision(pacman, wall)) {
                pacman.x -= pacman.velocityX;
                pacman.y -= pacman.velocityY;
                break;
            }
        }

        // GHOST MOVEMENT AND COLLISION
        for (Block ghost : ghosts) {

            if (collision(ghost, pacman)) {

                lives--;

                if (lives <= 0) {
                    gameOver = true;
                    return;
                }

                resetPositions();
                break;
            }

            if (ghost.y == tileSize * 9 &&
                ghost.direction != 'U' &&
                ghost.direction != 'D') {

                ghost.updateDirection('U');
            }

            ghost.x += ghost.velocityX;
            ghost.y += ghost.velocityY;

            for (Block wall : walls) {

                if (collision(ghost, wall) ||
                    ghost.x <= 0 ||
                    ghost.x + ghost.width >= boardWidth) {

                    ghost.x -= ghost.velocityX;
                    ghost.y -= ghost.velocityY;

                    char newDirection =
                        directions[random.nextInt(4)];

                    ghost.updateDirection(newDirection);
                    break;
                }
            }
        }

        // FOOD COLLISION
        Block foodEaten = null;

        for (Block food : foods) {

            if (collision(pacman, food)) {

                foodEaten = food;
                score += 10;

                if (score > highScore) {
                    highScore = score;
                    saveHighScore();
                }
            }
        }

        if (foodEaten != null) {
            foods.remove(foodEaten);
        }

        // WIN CONDITION
        if (foods.isEmpty()) {
            gameWon = true;
        }
    }

    // COLLISION
    public boolean collision(Block a, Block b) {

        return a.x < b.x + b.width &&
               a.x + a.width > b.x &&
               a.y < b.y + b.height &&
               a.y + a.height > b.y;
    }

    // RESET POSITIONS
    public void resetPositions() {

        pacman.reset();

        pacman.velocityX = 0;
        pacman.velocityY = 0;

        for (Block ghost : ghosts) {

            ghost.reset();

            char newDirection =
                directions[random.nextInt(4)];

            ghost.updateDirection(newDirection);
        }
    }

    // RESTART GAME
    private void restartGame() {

        score = 0;
        lives = 3;

        gameOver = false;
        gameWon = false;
        endDialogShown = false;

        loadMap();
        initializeGhosts();

        repaint();
        gameLoop.start();

        requestFocusInWindow();
    }

    // END GAME OPTIONS
    private void showEndDialog() {

        if (endDialogShown) {
            return;
        }

        endDialogShown = true;

        gameLoop.stop();

        String message = gameWon
            ? "Congratulations! You collected all the food."
            : "You lost all your lives.";

        String title = gameWon ? "YOU WIN!" : "GAME OVER";

        String[] options = {
            "PLAY AGAIN",
            "MAIN MENU",
            "EXIT GAME"
        };

        int choice = JOptionPane.showOptionDialog(
            this,
            message + "\nYour Score: " + score,
            title,
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.INFORMATION_MESSAGE,
            null,
            options,
            options[0]
        );

        if (choice == 0) {
            restartGame();

        } else if (choice == 1) {
            if (backToMenu != null) {
                backToMenu.run();
            }

        } else {
            System.exit(0);
        }
    }

    // GAME LOOP
    @Override
    public void actionPerformed(ActionEvent e) {

        move();
        repaint();

        if (gameOver || gameWon) {
            showEndDialog();
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyPressed(KeyEvent e) {}

    // KEYBOARD CONTROLS
    @Override
    public void keyReleased(KeyEvent e) {

        if (gameOver || gameWon) {
            return;
        }

        if (e.getKeyCode() == KeyEvent.VK_UP) {
            pacman.updateDirection('U');

        } else if (e.getKeyCode() == KeyEvent.VK_DOWN) {
            pacman.updateDirection('D');

        } else if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            pacman.updateDirection('L');

        } else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            pacman.updateDirection('R');
        }

        if (pacman.direction == 'U') {
            pacman.image = pacmanUpImage;

        } else if (pacman.direction == 'D') {
            pacman.image = pacmanDownImage;

        } else if (pacman.direction == 'L') {
            pacman.image = pacmanLeftImage;

        } else if (pacman.direction == 'R') {
            pacman.image = pacmanRightImage;
        }

        repaint();
    }
}
