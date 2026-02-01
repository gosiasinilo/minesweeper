import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {
            Minesweeper game = new Minesweeper();
            
            boolean isRunning = true;
            
            while (isRunning) {
                
                
                game.renderBoard();
                int row;
                int col;
                
                while (true) {
                    
                    while (true) {
                        System.out.println("Enter row (0-9): ");
                        
                        try {
                            row = Integer.parseInt(scanner.nextLine());
                            
                            if (row >= 0 && row <= 9) {
                                break;
                            } else {
                                System.out.println("Row must be between 0 and 9.");
                            }
                            
                        } catch (NumberFormatException e) {
                            System.out.println("Please enter a number.");
                        }
                    }
                    
                    
                    
                    
                    while (true) {
                        System.out.println("Enter column (0-9): ");
                        
                        try {
                            col = Integer.parseInt(scanner.nextLine());
                            
                            if (col >= 0 && col <= 9) {
                                break;
                            } else {
                                System.out.println("Column must be between 0 and 9.");
                            }
                            
                        } catch (NumberFormatException e) {
                            System.out.println("Please enter a number.");
                        }
                    }
                    if (game.repeatedInput(row, col)) {
                        System.out.println("Already checked, try again");
                        continue;
                    }
                    
                    break;
                }
                
                boolean hitMine = game.revealCell(row, col);
                
                if (hitMine) {
                    System.out.println("BOOM! Game over!!!");
                    game.renderBoard();
                    isRunning = false;
                } else if (game.hasWon()) {
                    System.out.println("You WON!");
                    game.renderBoard();
                    isRunning = false;
                }
            }
        }
    }
}