import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean masterRunning = true; // Controls the entire application lifecycle

        System.out.println("Welcome to the Grid Game!");

        while (masterRunning) {
            // ---- SECTION 1: RESET STATE & INITIALISATION ----
            char[][] grid = new char[5][5];
            boolean[][] bombGrid = new boolean[5][5];
            int playerRow = 0;
            int playerCol = 0;
            boolean levelRunning = true; // Controls the active gameplay loop

            // Wipe and build fresh empty grid visuals
            for (int i = 0; i < 5; i++) {
                for (int j = 0; j < 5; j++) {
                    if (i == 4 && j == 4) {
                        grid[i][j] = 'G';
                    } else {
                        grid[i][j] = '.';
                    }
                }
            }
            grid[playerRow][playerCol] = 'P';

            // ---- SECTION 2: DIFFICULTY SELECT MENU ----
            System.out.println("\n=== MAIN MENU ===");
            System.out.println("Select Difficulty:");
            System.out.println("(1) Easy [2 Bombs]");
            System.out.println("(2) Medium [10 Bombs]");
            System.out.println("(3) Hard [15 Bombs]");
            System.out.println("(4) MYSTERY MODE [1-23 Random Bombs!]");
            System.out.println("(5) Exit Application");

            int choice = scanner.nextInt();
            int totalBombs = 2;

            if (choice == 2) {
                totalBombs = 10;
            } else if (choice == 3) {
                totalBombs = 15;
            } else if (choice == 4) {
                // Formula shifts range up by 1 so minimum is 1, maximum is 23
                totalBombs = (int) (Math.random() * 23) + 1;
                System.out.println("🔮 Mystery Mode Selected! Seeding " + totalBombs + " hidden threats...");
            } else if (choice == 5) {
                System.out.println("Goodbye!");
                masterRunning = false;
                break;
            }

            // ---- SECTION 3: SEEDING LANDMINES ----
            int bombsPlaced = 0;
            while (bombsPlaced < totalBombs) {
                int bRow = (int) (Math.random() * 5);
                int bCol = (int) (Math.random() * 5);

                if (!bombGrid[bRow][bCol] && !(bRow == 0 && bCol == 0) && !(bRow == 4 && bCol == 4)) {
                    bombGrid[bRow][bCol] = true;
                    bombsPlaced++;
                }
            }

            System.out.println("Objective: Move your player to the G square without exploding.");
            System.out.println("Setup Complete! Press Enter to start running the maze...");
            scanner.nextLine(); // Clear scanner buffer trailing lines
            scanner.nextLine();

            // ---- SECTION 4: ACTIVE GAMEPLAY ENGINE LOOP ----
            while (levelRunning) {
                // Render Map Canvas
                for (int r = 0; r < 5; r++) {
                    for (int c = 0; c < 5; c++) {
                        System.out.print(grid[r][c] + "   ");
                    }
                    System.out.println("\n");
                }

                System.out.println("Where would you like to move? (W,A,S,D) or Q to return to menu");
                char userMovement = scanner.next().toUpperCase().charAt(0);

                if (userMovement == 'Q') {
                    System.out.println("Returning to Main Menu...");
                    levelRunning = false; // Escapes current gameplay loop
                    break;
                }

                // Process Directions with Collision Layer Interception
                if (userMovement == 'S') {
                    if (playerRow < 4) {
                        if (bombGrid[playerRow + 1][playerCol]) {
                            System.out.println("💥 BOOM! You stepped on a hidden bomb! Game Over!");
                            levelRunning = false; // Exits loop, moves back to main menu loop
                        } else {
                            grid[playerRow][playerCol] = '.';
                            playerRow = playerRow + 1;
                            grid[playerRow][playerCol] = 'P';
                        }
                    } else {
                        System.out.println("Out of bounds! You hit the bottom wall.");
                    }
                }
                else if (userMovement == 'W') {
                    if (playerRow > 0) {
                        if (bombGrid[playerRow - 1][playerCol]) {
                            System.out.println("💥 BOOM! You stepped on a hidden bomb! Game Over!");
                            levelRunning = false;
                        } else {
                            grid[playerRow][playerCol] = '.';
                            playerRow = playerRow - 1;
                            grid[playerRow][playerCol] = 'P';
                        }
                    } else {
                        System.out.println("Out of bounds! You hit the top wall.");
                    }
                }
                else if (userMovement == 'A') {
                    if (playerCol > 0) {
                        if (bombGrid[playerRow][playerCol - 1]) {
                            System.out.println("💥 BOOM! You stepped on a hidden bomb! Game Over!");
                            levelRunning = false;
                        } else {
                            grid[playerRow][playerCol] = '.';
                            playerCol = playerCol - 1;
                            grid[playerRow][playerCol] = 'P';
                        }
                    } else {
                        System.out.println("Out of bounds! You hit the left wall.");
                    }
                }
                else if (userMovement == 'D') {
                    if (playerCol < 4) {
                        if (bombGrid[playerRow][playerCol + 1]) {
                            System.out.println("💥 BOOM! You stepped on a hidden bomb! Game Over!");
                            levelRunning = false;
                        } else {
                            grid[playerRow][playerCol] = '.';
                            playerCol = playerCol + 1;
                            grid[playerRow][playerCol] = 'P';
                        }
                    } else {
                        System.out.println("Out of bounds! You hit the right wall.");
                    }
                }

                // Verify Win Mechanics
                if (playerRow == 4 && playerCol == 4) {
                    System.out.println("🏆 WELL DONE! VICTORY IS YOURS!");
                    levelRunning = false; // Clean shutdown of engine thread to prompt restart menu
                }

            } // End of ENGINE LOOP
        } // End of MASTER LOOP
    }
}