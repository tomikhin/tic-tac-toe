import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class TicTacToe {
    private static final int MINIMUM_GRID_SIZE = 3;
    private static final int MAXIMUM_GRID_SIZE = 10;
    private static final int EXIT_CHARACTER = 0;

    enum Character {
        X,
        O
    }

    private static boolean contains(int[] array, int target) {
        for (int value : array) {
            if (value == target) {return true;}
        }
        return false;
    }

    private static int getRow(int number, int gridSize) {
        if (number < 1 || number > gridSize * gridSize) {throw new IllegalArgumentException("Number must be between 1 and " + gridSize * gridSize + " for " + gridSize + "x" + gridSize + "grid");}
        return (number - 1) / gridSize;
    }

    private static int getCol(int number, int gridSize) {
        if (number < 1 || number > gridSize * gridSize) {throw new IllegalArgumentException("Number must be between 1 and " + gridSize * gridSize + " for " + gridSize + "x" + gridSize + "grid");}
        return (number - 1) % gridSize;
    }

    private static int indexesToNumber(int i, int j, int gridSize) {
        return gridSize * i + j + 1;
    }

    private static void getGrid(Character[][] grid, boolean isGridNumbered) {
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid.length; j++) {
                if (grid[i][j] == Character.X) {System.out.print("|" + Character.X);}
                else if (grid[i][j] == Character.O) {System.out.print("|" + Character.O);}
                else {
                    if (isGridNumbered) {System.out.print("|" + indexesToNumber(i, j, grid.length));}
                    else {System.out.print("| ");}
                }
            }
            System.out.print("|");
            System.out.println();
        }
    }

    private static boolean isWinHorizontal(Character[][] grid) {
        for (Character[] row : grid) {
            if (Arrays.stream(row).allMatch(character -> character == Character.X) || Arrays.stream(row).allMatch(character -> character == Character.O)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isWinVertical(Character[][] grid) {
        boolean isColumnWin = false;
        int countOfEquals = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid.length; j++) {
                if (j < grid.length - 1) {
                    if (grid[j][i] == grid[j + 1][i] && grid[j][i] != null && grid[j + 1][i] != null) countOfEquals++;
                }
            }
            if (countOfEquals == grid.length - 1) {
                isColumnWin = true;
                break;
            }
            countOfEquals = 0;
        }
        return isColumnWin;
    }

    private static boolean isWinPrimaryDiagonal(Character[][] grid) {
        boolean isPrincipalDiagonalWin = false;
        int countOfEquals = 0;
        for (int i = 0; i < grid.length; i++) {
            if (i < grid.length - 1) {
                if (grid[i][i] == grid[i + 1][i + 1] && grid[i][i] != null) countOfEquals++;
            }
        }
        if (countOfEquals == grid.length - 1) {
            isPrincipalDiagonalWin = true;
        }
        return isPrincipalDiagonalWin;
    }

    private static boolean isWinSecondaryDiagonal(Character[][] grid) {
        boolean isSecondaryDiagonalWin = false;
        int countOfEquals = 0;
        int iterJ = grid.length - 1;
        for (int i = 0; i < grid.length; i++) {
            for (int j = iterJ; j > -1; j--) {
                if (i < grid.length - 1 && j > 0) {
                    if (grid[i][j] == grid[i + 1][j - 1] && grid[i][j] != null) {
                        countOfEquals++;
                    }
                    iterJ--;
                    break;
                }
            }
        }
        if (countOfEquals == grid.length - 1) {
            isSecondaryDiagonalWin = true;
        }
        return isSecondaryDiagonalWin;
    }

    private static boolean isWin(Character[][] grid) {
        return isWinHorizontal(grid) || isWinVertical(grid) || isWinPrimaryDiagonal(grid) || isWinSecondaryDiagonal(grid);
    }

    private static void result(Character[][] grid, int numberOfTurns) {
        if (isWin(grid)) {
            int winnerIndex = numberOfTurns % 2 == 1 ? 1 : 2;
            System.out.println("Player " + winnerIndex + " wins!");
        }
        else if (numberOfTurns == grid.length * grid.length) {
            System.out.println("Draw!");
        }
    }

    public static void startGame() {
        System.out.println("Hi! This is a Tic-Tac-Toe game!");
        System.out.println("Player 1 is X, Player 2 is O");

        while (true) {
            Scanner sc = new Scanner(System.in);
            int gridSize;
            while (true) {
                try {
                    System.out.println("Please enter the size (from " + MINIMUM_GRID_SIZE + " to " + MAXIMUM_GRID_SIZE + ") of the grid. The grid of the size X*X will be created. Enter " + EXIT_CHARACTER + " to exit the game.");
                    gridSize = sc.nextInt();
                    if (gridSize >= MINIMUM_GRID_SIZE && gridSize <= MAXIMUM_GRID_SIZE) {
                        break;
                    } else if (gridSize == 0) {
                        System.out.println("Exiting the game...");
                        System.out.println("Exit.");
                        System.exit(0);
                    } else {
                        System.out.println("Invalid number. The grid can be from " + MINIMUM_GRID_SIZE + "x" + MINIMUM_GRID_SIZE + " up to " + MAXIMUM_GRID_SIZE + "x" + MAXIMUM_GRID_SIZE + ".");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input.");
                    sc.nextLine();
                }
            }

            Character[][] grid = new Character[gridSize][gridSize];
            getGrid(grid, true);
            int numberOfTurns = 0;
            int currentTurn;
            int[] occupiedCells = new int[gridSize * gridSize];

            while (!isWin(grid) && numberOfTurns < gridSize * gridSize) {
                while (true) {
                    try {
                        System.out.println("Please enter a number from 1 to " + gridSize * gridSize + ". Enter 0 to exit the game.");
                        currentTurn = sc.nextInt();
                        if (currentTurn >= 1 && currentTurn <= gridSize * gridSize) {
                            if (!contains(occupiedCells, currentTurn)) {
                                break;
                            }
                            System.out.println("This cell is already occupied!");
                        } else if (currentTurn == 0) {
                            System.out.println("Exiting the game...");
                            System.out.println("Exit.");
                            System.exit(0);
                        } else {
                            System.out.println("Invalid number.");
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Invalid input.");
                        sc.nextLine();
                    }
                }

                grid[getRow(currentTurn, gridSize)][getCol(currentTurn, gridSize)] = numberOfTurns % 2 == 0 ? Character.X : Character.O;
                occupiedCells[currentTurn - 1] = currentTurn;
                numberOfTurns++;
                getGrid(grid, false);
                System.out.println(numberOfTurns);
            }
            result(grid, numberOfTurns);
            int countIfToSkipNextLine = 0;
            while (true) {
                System.out.println("Do you want to play again? (Y/N)");
                if (countIfToSkipNextLine == 0) sc.nextLine();
                String playAgain = sc.nextLine();
                if (playAgain.equalsIgnoreCase("Y")) {
                    System.out.println("Great! New game!");
                    break;
                } else if (playAgain.equalsIgnoreCase("N")) {
                    System.out.println("Exiting the game...");
                    System.out.println("Exit.");
                    System.exit(0);
                }
                else {
                    System.out.println("Not an option. Invalid input.");
                    countIfToSkipNextLine++;
                }
            }
        }
    }
}
