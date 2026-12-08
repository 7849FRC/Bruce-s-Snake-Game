enum CellType { EMPTY, FOOD, SNAKE_NODE }

class Cell {
    int row, col;
    CellType type;
    public Cell(int r, int c) { row = r; col = c; type = CellType.EMPTY; }
    public void setType(CellType t) { type = t; }
}
