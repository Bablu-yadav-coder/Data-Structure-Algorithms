package Backtracting;

import java.util.*;

public class RatInMaze {

    public static void printPath(int path[][]) {
        System.out.println("_________Rat In Maze________");
        for (int i = 0; i < path.length; i++) {
            for (int j = 0; j < path.length; j++) {
                System.out.print(path[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void ratInMaze(int maze[][], int row, int col, List<String> ans, String path, int visited[][]) {

        if (row < 0 || col < 0 || row >= maze.length || col >= maze.length || maze[row][col] == 0 || maze[row][col] == -1 ) {
            return;
        }

        if (row == maze.length - 1 && col == maze.length - 1) {
            ans.add(path);
            System.out.println(path);
            printPath(visited);
            return;
        }
        visited[row][col] = 1;
        maze[row][col] = -1;

        ratInMaze(maze, row + 1, col, ans, path + "D", visited);
        ratInMaze(maze, row, col + 1, ans, path + "R", visited);
        ratInMaze(maze, row - 1, col, ans, path + "U", visited);
        ratInMaze(maze, row, col - 1, ans, path + "L", visited);

        // backtracking
        maze[row][col] = 1;

        visited[row][col] = 0;

    }


    public static void letterCombi(String str, String newStr, int idx) {

        if(idx == str.length()) {
            System.out.println(newStr);
            return;
        }

        char ch = str.charAt(idx);

        if(Character.isDigit(ch)) {
            letterCombi(str, newStr+ch, idx+1);
        } else  {
            letterCombi(str, newStr+Character.toLowerCase(ch), idx+1);
            letterCombi(str, newStr+Character.toUpperCase(ch), idx+1);
        }
    } 

    public static void main(String args[]) {
        int maze[][] = {
                { 1, 0, 0, 1 },
                { 1, 1, 0, 0 },
                { 1, 1, 0, 0 },
                { 1, 1, 1, 1 }
        };

        int n = maze.length;
        int visited[][] = new int[n][n];

        List<String> list = new ArrayList<>();

        ratInMaze(maze, 0, 0, list, "", visited);

        System.out.println(list);

    }
}
