import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        char[][] grid = new char[5][5];

        int playerRow = 0;
        int playerCol = 0;

        // Initialize the empty grid
        for(int i = 0; i < 5; i++) {
            for(int j = 0; j < 5; j++) {
                grid[i][j] = '.';
            }
        }
        grid[playerRow][playerCol] = 'P';

        System.out.println("Welcome to the Grid Game! Type START to begin playing");
        String userInput = scanner.nextLine();

        if (userInput.equalsIgnoreCase("START")) {

            // MAIN ENGINE LOOP
            while (true) {

                // 1. Print the grid
                for (int r = 0; r < 5; r++) {
                    for (int c = 0; c < 5; c++) {
                        System.out.print(grid[r][c] + "   ");
                    }
                    System.out.println();
                    System.out.println();
                }

                // 2. Get user input
                System.out.println("Where would you like to move? (W,A,S,D) or Q to quit");
                char userMovement = scanner.next().toUpperCase().charAt(0);

                // 3. Handle Quit condition
                if (userMovement == 'Q') {
                    System.out.println("Thanks for playing!");
                    break;
                }

                // 4. Clean Movement Logic with Boundary Controls
                if (userMovement == 'S') {
                    // Safety check: Can only move down if row is less than 4
                    if (playerRow < 4) {
                        grid[playerRow][playerCol] = '.';
                        playerRow = playerRow + 1;
                        grid[playerRow][playerCol] = 'P';
                    } else {
                        System.out.println("Out of bounds! You hit the bottom wall.");
                    }
                }

                else if (userMovement == 'W') {
                    // Safety check: Can only move up if row is greater than 0
                    if (playerRow > 0) {
                        grid[playerRow][playerCol] = '.';
                        playerRow = playerRow - 1;
                        grid[playerRow][playerCol] = 'P';
                    } else {
                        System.out.println("Out of bounds! You hit the top wall.");
                    }
                }

                else if (userMovement == 'A') {
                    // Safety check: Can only move left if col is greater than 0
                    if (playerCol > 0) {
                        grid[playerRow][playerCol] = '.';
                        playerCol = playerCol - 1;
                        grid[playerRow][playerCol] = 'P';
                    } else {
                        System.out.println("Out of bounds! You hit the left wall.");
                    }
                }

                else if (userMovement == 'D') {
                    // Safety check: Can only move right if col is less than 4
                    if (playerCol < 4) {
                        grid[playerRow][playerCol] = '.';
                        playerCol = playerCol + 1;
                        grid[playerRow][playerCol] = 'P';
                    } else {
                        System.out.println("Out of bounds! You hit the right wall.");
                    }
                }

            } // End of MAIN ENGINE LOOP
        } else {
            return;
        }
    }
}