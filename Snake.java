import java.util.ArrayList;

public class Snake {
    public int size = 3;
    public int xD = 1;
    public int yD = 0;
    public boolean alive = true;
    public int growthPending = 0;
    public boolean rotationRequest = false;
    public Cell head = new Cell(7, 5);
    
    ArrayList<Cell> body = new ArrayList<>();

    Snake() {
         
        this.head.setType(CellType.SNAKE_NODE);

        for (int i = 1; i <= size; i++) {
            Cell bodyCell = new Cell(head.row, head.col-i);
            bodyCell.setType(CellType.SNAKE_NODE);
            this.body.addLast(bodyCell);
        }
    }

    // Only used for the cell shifting during movement
    private void shiftCell(Cell cell) {
        cell.col += -xD;
        cell.row += -yD;
    }

    public void grow() {
        this.size++;
        this.growthPending++;
    }

    public boolean bodyCollided() {
        for (Cell bodyCell : this.body) {
            if (this.head.row == bodyCell.row && this.head.col == bodyCell.col) {
                return true;
            }
        }
        return false;
    }
    
    void rotateSnake(String direction, int value) {
        if (this.rotationRequest == true) {
            return;
        }

        this.rotationRequest = true;

        if (direction.equals("x")) {
            this.xD = value;
            this.yD = 0;
        } else if (direction.equals("y")) {
            this.yD = value;
            this.xD = 0;
        }

    }
//test
    public void move() {
        if (this.growthPending <= 0) {
            this.growthPending = 0;
            this.body.remove(this.body.size() - 1);
        } else {
            this.growthPending--;
        }
       
        
        this.head.row += yD;
        this.head.col += xD;

       Cell bodyCell = new Cell(head.row, head.col);
       bodyCell.setType(CellType.SNAKE_NODE);
       shiftCell(bodyCell);
        this.body.addFirst(bodyCell);
        
    }
}
