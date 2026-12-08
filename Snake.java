import java.util.ArrayList;
import java.util.List;

public class Snake {
    int size = 3;
    int xD = 1;
    int yD = 0;

    Cell head = new Cell(7, 5);
    ArrayList<Cell> body = new ArrayList<>();

    public void test() {

    }

    Snake() {
        for (int i = 1; i <= size; i++) {
            Cell bodyCell = new Cell(head.row, head.col-i);

            body.addLast(bodyCell);
        }
    }
}
