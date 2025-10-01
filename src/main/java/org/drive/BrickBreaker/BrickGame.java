package org.drive.BrickBreaker;

import java.util.Scanner;

public class BrickGame {
    public static void main(String[] args) {
        org.drive.Brick.GameBoard gameBoard = new org.drive.Brick.GameBoard(7, 7);
        
        // Place initial bricks
        gameBoard.placeBrick(2, 2, 2);
        gameBoard.placeBrick(2, 3, 2);
        gameBoard.placeBrick(2, 4, 2);
        gameBoard.placeBrick(3, 2, 2);
        gameBoard.placeBrick(3, 3, 2);
        gameBoard.placeBrick(3, 4, 2);

        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            gameBoard.displayBoard();
            
            if (gameBoard.getRemainingLives() <= 0) {
                System.out.println("Game Over! No lives remaining.");
                System.exit(0);
            }

            System.out.print("Enter direction (st/lt/rt): ");
            String direction = scanner.next().toLowerCase();

            int[] currentPos = gameBoard.getBallLocation();
            
            switch (direction) {
                case "lt" -> gameBoard.moveBall(currentPos[0], currentPos[1], -1, -1);
                case "rt" -> gameBoard.moveBall(currentPos[0], currentPos[1], -1, 1);
                case "st" -> gameBoard.moveBall(currentPos[0], currentPos[1], -1, 0);
                default -> System.out.println("Invalid direction! Use st, lt, or rt.");
            }
        }
    }
} 