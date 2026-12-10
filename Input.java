import java.awt.event.*;
import javax.swing.*;
import java.util.ArrayList;

public class Input extends JFrame implements KeyListener {
    //ArrayList<Integer> keyEvents = new ArrayList<>();

    public Input() {

    }

    @Override
    public void keyPressed(KeyEvent e) {
//        if (keyEvents.length >= 1) { return; }
//        keyEvents[keyEvents.length] = e.getKeyCode();
//
//        int key = keyEvents.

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

            // Running in a new thread because of start game loop.
            Runnable task = () -> {
                Main.restartGame(); // Restart the game when space is pressed and the snake is dead
            };

            // Spawn the thread
            new Thread(task).start();



        }
    }

    @Override
    public void keyReleased(KeyEvent e) {

    }


    @Override
    public void keyTyped(KeyEvent e) {

    }
}
