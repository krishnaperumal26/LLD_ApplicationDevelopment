package org.drive.MazeRunner;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class ShortestPathWithBlockOrHoleOrMonster {
    static int[] dx = {-1,-1,-1,0,0,1,1,1};
    static int[] dy = {-1,0,1,-1,1,-1,0,1};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Grid Size :");
        int n = sc.nextInt();

        char[][] grid = new char[n][n];
        for(int i=0;i<n;i++){
            Arrays.fill(grid[i],'0');
        }

        System.out.println("Enter Start Position :");
        int sX = sc.nextInt();
        int sY = sc.nextInt();
        grid[sX][sY] = 'S';

        System.out.println("Enter End Position :");
        int eX = sc.nextInt();
        int eY = sc.nextInt();
        grid[eX][eY] = 'E';

        System.out.println("Enter Number of Pit holes :");
        int pCount = sc.nextInt();
        for(int i=0;i<pCount;i++){
            System.out.println("Enter the Pit holes position :");
            int pX = sc.nextInt();
            int pY = sc.nextInt();
            grid[pX][pY] = 'P';
        }

        for(char[] row : grid){
            System.out.println(Arrays.toString(row));
        }

        int distance = findShortestDistance(grid,n);
        System.out.println("Shortest distance is "+distance);

    }

    static class Point
    {
        int x;
        int y;
        int distance;
        public Point(int x, int y, int distance)
        {
            this.x = x;
            this.y = y;
            this.distance = distance;
        }
    }
    private static int findShortestDistance(char[][] grid, int n) {
        Point start = null, end = null;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]=='S')
                {
                    start = new Point(i,j,0);
                }
                else if(grid[i][j]=='E')
                {
                    end = new Point(i,j,1);
                }
            }
        }

        if(start==null || end==null)
            return -1;

        if(start.x==end.x && start.y==end.y)
        {
            return start.distance;
        }

        Queue<Point> queue = new LinkedList<>();
        boolean[][] visited = new boolean[n][n];
        queue.offer(start);
        visited[start.x][start.y] = true;

        while(!queue.isEmpty()) {
            Point currentPoint = queue.poll();


            for (int i = 0; i < dx.length; i++) {
                int newX = currentPoint.x + dx[i];
                int newY = currentPoint.y + dy[i];

                if(isValid(newX, newY, n) && !visited[newX][newY] && grid[newX][newY]!='P')
                {
                    queue.offer(new Point(newX, newY, currentPoint.distance+1));
                    visited[newX][newY] = true;
                }

            }
        }
        return -1;
    }

    static boolean isValid(int x, int y, int n)
    {
        return (x>=0 && x<n && y>=0 && y<n);
    }
}

