public class Minesweeper {

    private int size = 10;
    private int[][] mines;         
    private int[][] howManyMines;  
    private boolean[][] revealed;  

    public Minesweeper() {
        mines = new int[size][size];
        howManyMines = new int[size][size];
        revealed = new boolean[size][size];

        placeMines();
        calculateNumbers();
    }

    public boolean repeatedInput(int row, int col) {
    return revealed[row][col];
}

    private void placeMines() {
        int minesPlaced = 0;
        while (minesPlaced < 10) {
            int row = (int) (Math.random() * size);
            int col = (int) (Math.random() * size);

            if (mines[row][col] == 0) {
                mines[row][col] = 1;
                minesPlaced++;
            }
        }
    }

    
    private void calculateNumbers() {
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (mines[row][col] == 1) {
                    howManyMines[row][col] = -1;
                } else {
                    howManyMines[row][col] = minesAround(row, col);
                }
            }
        }
    }

   
    private int minesAround(int row, int col) {
        int count = 0;

        for (int r = row - 1; r <= row + 1; r++) {
            for (int c = col - 1; c <= col + 1; c++) {
                if (r == row && c == col) continue; 
                if (r >= 0 && r < size && c >= 0 && c < size) {
                    if (mines[r][c] == 1) count++;
                }
            }
        }

        return count;
    }

 
    public boolean revealCell(int row, int col) {
        revealed[row][col] = true;
        return mines[row][col] == 1;
    }

    public boolean hasWon() {
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (mines[row][col] == 0 && !revealed[row][col]) {
                    return false;
                }
            }
        }
        return true;
    }

  
    public void renderBoard() {

        System.out.print("  ");
        for (int col = 0; col < size; col++) {
            System.out.print(col + " ");
        }
        System.out.println();

        for (int row = 0; row < size; row++) {
            System.out.print(row + " "); 
            for (int col = 0; col < size; col++) {
                if (!revealed[row][col]) {
                    System.out.print("? ");
                } else if (mines[row][col] == 1) {
                    System.out.print("* ");
                } else if (howManyMines[row][col] == 0) {
                    System.out.print("  "); 
                } else {
                    System.out.print(howManyMines[row][col] + " ");
                }
            }
            System.out.println();
        }
    }
}
