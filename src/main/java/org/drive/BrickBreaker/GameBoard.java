package org.drive.BrickBreaker;

import java.util.HashMap;
import java.util.Map;

public class GameBoard {
    private static final String WALL = "w";
    private static final String BRICK = "1";
    private static final String GROUND = "g";
    private static final String BALL = "o";
    private static final String EMPTY = " ";

    private final String[][] board;
    private final Map<Integer, Integer> brickStrengths;
    private int[] ballPosition;
    private int lives;

    public GameBoard(int rows, int cols) {
        board = new String[rows][cols];
        brickStrengths = new HashMap<>();
        lives = 5;
        initializeBoard();
        placeInitialBall();
    }

    private void initializeBoard() {
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[0].length; col++) {
                if (row == 0 || col == 0 || col == board[0].length - 1) {
                    board[row][col] = WALL;
                } else if (row == board.length - 1) {
                    board[row][col] = GROUND;
                } else {
                    board[row][col] = EMPTY;
                }
            }
        }
    }

    private void placeInitialBall() {
        int row = board.length - 1;
        int col = board[0].length / 2;
        board[row][col] = BALL;
        ballPosition = new int[]{row, col};
    }

    public void placeBrick(int row, int col, int strength) {
        board[row][col] = BRICK;
        //This unique number helps track each brick's strength
        int position = calculatePosition(row, col);
        brickStrengths.put(position, strength);
    }

    private int calculatePosition(int row, int col) {
        //For example, in a 7x7 grid:
        //  Position (2,2) becomes: (2 * 7) + 2 + 1 = 17
        //Position (3,3) becomes: (3 * 7) + 3 + 1 = 25
        return (row * board[0].length) + col + 1;
    }

    public void moveBall(int startRow, int startCol, int rowDir, int colDir) {
        moveBallInDirection(startRow, startCol, rowDir, colDir);
        //This checks if the ball is not on the board
        if (!board[startRow][startCol].equals(BALL)) {
            //This updates the board to show the ball in its new position
            board[startRow][startCol] = GROUND;
        }
    }

    private void moveBallInDirection(int row, int col, int rowDir, int colDir) {
        while (!board[row][col].equals(WALL)) {
            if (board[row][col].equals(BRICK)) {
                handleBrickCollision(row, col);
                return;
            }
            animateBallMovement(row, col);
            col += colDir;
            row += rowDir;
        }

        handleWallCollision(row, col);
        //This reverses the ball's direction
        rowDir = 0;
        //This reverses the ball's horizontal direction
        colDir *= -1;
        //This moves the ball down if it's not already on the ground
        if (colDir == 0) {
            moveBallDown(row + 1, col);
        } else {
            //This recursively calls the moveBallInDirection method to continue the ball's movement
            moveBallInDirection(row, col + colDir, rowDir, colDir);
        }
    }

    private void handleBrickCollision(int row, int col) {
        //This moves the ball down if it's not already on the ground
        moveBallDown(row, col);
    }

    private void handleWallCollision(int row, int col) {
        board[row][col] = BALL;
        //This displays the current state of the board
        displayBoard();
        //This pauses the game for 1 second
        pause();
        //This updates the board to show the ball in its new position
        board[row][col] = WALL;
    }

    private void moveBallDown(int startRow, int col) {
        int row = startRow;
        //This moves the ball down the board    
        while (row < board.length) {
            animateBallMovement(row, col);
            row++;
        }
        //This updates the ball's position to the new row   
        ballPosition = new int[]{row - 1, col};
        //This updates the board to show the ball in its new position
        board[ballPosition[0]][ballPosition[1]] = BALL;
    }

    private void animateBallMovement(int row, int col) {
        if (board[row][col].equals(BRICK)) {
            reduceBrickStrength(row, col);
            if (brickStrengths.get(calculatePosition(row, col)) == 0) {
                board[row][col] = EMPTY;
            }
        } else {
            //This updates the board to show the ball in its new position       
            board[row][col] = BALL;
            //This displays the current state of the board
            displayBoard();
            //This pauses the game for 1 second
            pause();
            //This updates the board to show the ball in its new position
            board[row][col] = EMPTY;
        }
    }

    private void reduceBrickStrength(int row, int col) {
        int position = calculatePosition(row, col);
        lives--;
        if (lives >= 0) {
            brickStrengths.put(position, brickStrengths.get(position) - 1);
        }
    }

    private void pause() {
        try {
            //This pauses the game for 1 second
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void displayBoard() {
        for (String[] row : board) {
            for (String cell : row) {
                System.out.print(cell + " ");
            }
            System.out.println();
        }
        System.out.println("Remaining lives: " + lives);
    }

    public int[] getBallLocation() {
        return ballPosition;
    }

    public int getRemainingLives() {
        return lives;
    }
} 