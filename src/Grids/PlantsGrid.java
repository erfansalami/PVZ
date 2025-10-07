package Grids;
import Plants.Plants;


public class PlantsGrid {
    public final Plants[][] grid;
    private int rows;
    private int cols;
    public  boolean[][] burnedCells = new boolean[5][9];


    public PlantsGrid(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.grid = new Plants[rows][cols];
        this.burnedCells = new boolean[rows][cols];

    }

    // اضافه کردن گیاه به گرید
    public void addPlant(Plants plant, int row, int col) {
        if (isValidPosition(row, col) && grid[row][col] == null &&!plant.getClass().getName().equals("CoffeeBean")) {
            grid[row][col] = plant;
        }else  {
            System.out.println("Plants already exist");
        }
    }

    // حذف گیاه از گرید
    public void removePlant(int row, int col) {
        if (isValidPosition(row, col)) {
            Plants removed = grid[row][col];
            grid[row][col] = null;
            System.out.println("Plants removed"+row+","+col);
        }
    }

    public void burnCell(int row, int col) {
        if (isValidPosition(row, col)) {
            burnedCells[row][col] = true;
        }
    }
    public boolean isBurned(int row, int col) {
        return isValidPosition(row, col) && burnedCells[row][col];
    }

    public boolean HasPlant(int row, int col) {
        return isValidPosition(row, col) && grid[row][col] != null;
    }

    public Plants getPlant(int row, int col) {
        return HasPlant(row, col) ? grid[row][col] : null;//عملگر دوگانه یعنی اگه نبودی چیزی نال برگردونه اگه نبود هم که گیاهو برگردونه
    }

    // موقعیتش درسته؟
    boolean isValidPosition(int row, int col) {
        return row >= 0 && row < rows && col >= 0 && col < cols;
    }
}