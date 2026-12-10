import java.awt.event.*;
import javax.swing.*;

public class Input extends JFrame implements KeyListener {
    public Input() {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_W && Main.snake.yD == 0) {
            // Move up
            Main.snake.rotateSnake("y", -1); // Move up
        } else if (e.getKeyCode() == KeyEvent.VK_S && Main.snake.yD == 0) {
            // Move down
            Main.snake.rotateSnake("y", 1);
        } else if (e.getKeyCode() == KeyEvent.VK_A && Main.snake.xD == 0) {
            // Move left
            Main.snake.rotateSnake("x", -1);
        } else if (e.getKeyCode() == KeyEvent.VK_D && Main.snake.xD == 0) {
            // Move right
            Main.snake.rotateSnake("x", 1);
        } else if (e.getKeyCode() == KeyEvent.VK_UP && Main.snake.yD == 0) {
            // Move up
            Main.snake.rotateSnake("y", -1);
        } else if (e.getKeyCode() == KeyEvent.VK_DOWN && Main.snake.yD == 0) {
            // Move down
            Main.snake.rotateSnake("y", 1);
        } else if (e.getKeyCode() == KeyEvent.VK_LEFT && Main.snake.xD == 0) {
            // Move left
            Main.snake.rotateSnake("x", -1);
        } else if (e.getKeyCode() == KeyEvent.VK_RIGHT && Main.snake.xD == 0) {
            // Move right
            Main.snake.rotateSnake("x", 1);
        }

        if (e.getKeyCode() == KeyEvent.VK_SPACE && Main.snake.alive == false) {
            // Exit the game
            Main.restartGame(); // Restart the game when space is pressed and the snake is dead
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {

    }


    @Override
    public void keyTyped(KeyEvent e) {

    }
}
