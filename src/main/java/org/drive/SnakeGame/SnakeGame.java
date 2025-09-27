package org.drive.SnakeGame;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;
import java.util.Scanner;

public class SnakeGame {
    private static int N;
    private static char[][] board;
    private static Queue<Node> snake = new LinkedList<>();
    private static Random random = new Random();
    private static boolean isGameOver = false;
    private static int currentRow = 0;
    private static int currentCol = 0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter N : ");
        N = scanner.nextInt();
        scanner.nextLine();

        initializeSnakeGame();

        while (!isGameOver) {
            printBoard();

            System.out.print("\nEnter Direction (w, s, a, d) : ");

            char direction = scanner.nextLine().charAt(0);
            int tempRow = currentRow;
            int tempcol = currentCol;

            switch (direction) {
                case 'w': {
                    if (isValidMove(--tempRow, tempcol)) {
                        makeMove(tempRow, tempcol, '^');
                    }
                    break;
                }
                case 's': {
                    if (isValidMove(++tempRow, tempcol)) {
                        makeMove(tempRow, tempcol, 'v');
                    }
                    break;
                }
                case 'a': {
                    if (isValidMove(tempRow, --tempcol)) {
                        makeMove(tempRow, tempcol, '<');
                    }
                    break;
                }
                case 'd': {
                    if (isValidMove(tempRow, ++tempcol)) {
                        makeMove(tempRow, tempcol, '>');
                    }
                    break;
                }
                default: {
                    System.out.println("\nInvalid direction...");
                }
            }
        }
        printBoard();
        scanner.close();
    }

    private static void initializeSnakeGame() {
        board = new char[N][N];
        populateBoard();
        board[0][0] = '>';
        snake.add(new Node(0, 0));
        addFood();
    }

    private static void makeMove(int row, int col, char head) {
        if (board[row][col] == '.') {
            Node tail = snake.poll();
            board[tail.getRow()][tail.getCol()] = '.';
            snake.add(new Node(row, col));
            if (snake.size() != 1) {
                board[currentRow][currentCol] = '*';
            }
            board[row][col] = head;
        } else if (board[row][col] == 'O') {
            board[currentRow][currentCol] = '*';
            board[row][col] = head;
            snake.add(new Node(row, col));
            if (hasWon()) {
                return;
            }
            addFood();
        } else if (board[row][col] == '*') {
            Node tail = snake.poll();
            if (tail.getRow() == row && tail.getCol() == col) {
                board[tail.getRow()][tail.getCol()] = '.';
                snake.add(new Node(row, col));
                if (snake.size() != 1) {
                    board[currentRow][currentCol] = '*';
                }
                board[row][col] = head;
            } else {
                isGameOver = true;
                board[currentRow][currentCol] = '*';
                board[row][col] = head;
                System.out.println("\nGame over, Snake bite itself..");
                return;
            }
        }
        currentRow = row;
        currentCol = col;
    }

    private static boolean hasWon() {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (board[i][j] == '.') {
                    return false;
                }
            }
        }
        isGameOver = true;
        System.out.println("\nGame over, you won!!");
        return true;
    }

    private static boolean isValidMove(int row, int col) {
        if (0 > row || row >= N || 0 > col || col >= N) {
            isGameOver = true;
            System.out.println("\nGame over, Snake hit the wall...");
            return false;
        }
        return true;
    }

    private static void addFood() {
        int randomRow = random.nextInt(N);
        int randomCol = random.nextInt(N);
        while (board[randomRow][randomCol] != '.') {
            randomRow = random.nextInt(N);
            randomCol = random.nextInt(N);
        }
        board[randomRow][randomCol] = 'O';
    }

    private static void printBoard() {
        System.out.println();
        System.out.println("= ".repeat(N + 2));
        for (int i = 0; i < N; i++) {
            System.out.print("= ");
            for (int j = 0; j < N; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println("=");
        }
        System.out.println("= ".repeat(N + 2));
    }

    private static void populateBoard() {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                board[i][j] = '.';
            }
        }
    }
}
