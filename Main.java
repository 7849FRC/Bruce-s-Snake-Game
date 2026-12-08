import javax.swing.*;
import java.awt.*;

// The games frame rate is 1 tick.

// When ran, the game beings immedietly.

// movement: WASD or arrow keys.
// Only able to turn to the relative direction of forward direction

// Map is 20x20, snake will start with 2 body, with 1 head.
// Snake head will start at r:7 c: 5

public class Main extends JPanel {
    static JFrame frame = new JFrame("Snake");
    static JPanel panel = new Main();
    static JLabel foodCounter = new JLabel("Food: ");
    static Snake snake = new Snake();
    static JLabel endLabel = new JLabel("Your final size:");


    final int cellSize = 35;

    public Main() {

    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(new Color(0,150,0));
        g.fillRect(0,0,700,50);

        g.setColor(new Color(150,200,150));
        g.fillRect(0, 50, 700, 700);

        // Head
        g.setColor(Color.GREEN);
        g.fillRect(snake.head.col * cellSize, (snake.head.row*cellSize) + 50, cellSize, cellSize);


        //Body
        for (int i = 0; i < snake.body.size(); i++) {
            Cell bodycell = snake.body.get(i);

            g.setColor(new Color(0,150,0));
            g.fillRect(bodycell.col * cellSize, bodycell.row * cellSize + 50, cellSize, cellSize);
        }
    }

    static void endGame() {
        endLabel.setSize(200,200);
    }

    static void main(String[] args) {
        frame.setSize(700,750);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);


        endLabel.setFont(new Font("Serif", Font.BOLD, 30));
        foodCounter.setFont(new Font("Serif", Font.BOLD, 15));
        foodCounter.setForeground(Color.white);
        endLabel.setVisible(true);
        foodCounter.setVisible(true);

        panel.setBackground(Color.black);
        panel.setLayout(null);

        foodCounter.setBounds(50,0,500,50);
        //endLabel.setBounds(700 / 2 - 200,750/2,200,100);
        panel.add(endLabel);
        panel.add(foodCounter);

        frame.add(panel);


        frame.setVisible(true);
    }
}