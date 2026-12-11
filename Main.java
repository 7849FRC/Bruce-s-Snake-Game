import javax.swing.*;
import java.awt.*;

// The games frame rate is 1 tick.

// When ran, the game beings immedietly.

// movement: WASD or arrow keys.
// Only able to turn to the relative direction of forward direction

// Map is 20x20, snake will start with 2 body, with 1 head.
// Snake head will start at r:7 c: 5

public class Main extends JPanel {
    final static int tickSpeed = 200;
    final static int mapSizex = 15, mapSizey = 15;

    static JFrame frame = new JFrame("Snake");
    static JPanel panel = new Main();
    static JLabel foodCounter = new JLabel("Food: 0");
    static Snake snake = new Snake();
    static JLabel endLabel = new JLabel("SPACE to restart.");
    static Cell apple = new Cell(7, 9);

    final int cellSize = 700 / mapSizex;

    public Main() {
        Input input = new Input();
        this.addKeyListener(input);
        this.setFocusable(true);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(new Color(0,150,0));
        g.fillRect(0,0,700,50);

        g.setColor(new Color(150,200,150));
        g.fillRect(0, 50, 700, 700);

        // Apple
        g.setColor(Color.RED);
        g.fillRect(apple.col * cellSize, apple.row * cellSize + 50, cellSize, cellSize);

        // Head
        g.setColor(Color.GREEN);
        g.fillRect(snake.head.col * cellSize , (snake.head.row*cellSize) + 50, cellSize, cellSize);


        //Body
        for (int i = 0; i < snake.body.size(); i++) {
            Cell bodycell = snake.body.get(i);

            g.setColor(new Color(0,150,0));
            g.fillRect(bodycell.col * cellSize, bodycell.row * cellSize + 50, cellSize, cellSize);
        }
    }

    static void endGame() {
         endLabel.setVisible(true);
    }

    static void newApple() {
        apple.row = (int)(Math.random() * mapSizey);
        apple.col = (int)(Math.random() * mapSizex);

        // Makes sure apple not on snake.
        for (Cell bodycell : snake.body) {
            if (apple.row == bodycell.row && apple.col == bodycell.col || apple.row == snake.head.row && apple.col == snake.head.col) {
                newApple();
                return;
            }
        }
    }

    static void restartGame() {
        foodCounter.setText("Food: 0");
        endLabel.setSize(500,200);
        snake = new Snake();
        apple = new Cell(7, 9);
        panel.repaint();

        endLabel.setVisible(false);

        startGame();
    }

    static void startGame() {
        while (snake.alive == true) {
            snake.move();
              if (snake.head.row >= mapSizey || snake.head.row < 0 || snake.head.col >= mapSizex || snake.head.col < 0) {
                snake.alive = false;
                break;
            }

             if (snake.head.row == apple.row && snake.head.col == apple.col) {
                foodCounter.setText("Food: " + (snake.size - 2));
                snake.grow();
                newApple();
            }


            if (snake.bodyCollided()) {
                snake.alive = false;
                break;
            }

            panel.repaint();
           
            new Wait(tickSpeed);
            snake.rotationRequest = false;
        }

       
        endGame();
    }

    static void main(String[] args) {
        frame.setSize(800,800);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);


        endLabel.setFont(new Font("Serif", Font.BOLD, 30));
        foodCounter.setFont(new Font("Serif", Font.BOLD, 15));
        foodCounter.setForeground(Color.white);
        endLabel.setVisible(false);
        foodCounter.setVisible(true);

        panel.setBackground(Color.black);
        panel.setLayout(null);

        foodCounter.setBounds(50,0,500,50);
        endLabel.setBounds(700 / 2 - 200,750/2,500,100);
        panel.add(endLabel);
        panel.add(foodCounter);

        frame.add(panel, BorderLayout.CENTER);


        frame.setVisible(true);

        startGame();
    }
}