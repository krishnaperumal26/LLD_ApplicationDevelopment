package org.drive.MazeRunner;
import java.util.*;
public class ShortestPathWithDiagonal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter matrix dimension (n x n) : ");
        int n =sc.nextInt();

        char[][] matrix = new char[n][n];
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                matrix[i][j] = '0';
            }
        }

        System.out.println("Enter the Adventurer position (row col) :");
        int aRow = sc.nextInt();
        int aCol = sc.nextInt();
        matrix[aRow][aCol] = 'A';

        System.out.println("Enter the destination (row col) :");
        int dRow = sc.nextInt();
        int dCol = sc.nextInt();
        matrix[dRow][dCol] = 'D';

        //print the matrix
        for(int i=0;i<n;i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
        //Calculate the shortest path
        int shortestPath = findShortestPath(aRow, aCol, dRow, dCol);
        System.out.println("Shortest Path is "+shortestPath);
    }
    public static int findShortestPath(int startX, int startY, int endX, int endY) {
        // Using Chebyshev distance formula for 8-directional movement
        // This gives us the minimum number of moves needed
        //considering diagonal
//        return Math.max(Math.abs(startX-endX), Math.abs(startY-endY));
        //Without diagonal
        return Math.abs(startX-endX) + Math.abs(startY-endY);
    }
}
