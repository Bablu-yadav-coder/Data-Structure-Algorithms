package Backtracting;

import java.util.*;

public class Main {

    public static void changeArr(int arr[], int i, int val) {
        if (i == arr.length) {
            printArr(arr);
            return;
        }
        arr[i] = val;
        changeArr(arr, i + 1, val + 1); // recursive call
        arr[i] -= 2; // decrease val during backtrack
    }

    public static void printArr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void subset(int arr[], int idx, List<Integer> list) {

        if (arr.length == idx) {
            System.out.println(list);
            return;
        }

        int ele = arr[idx];
        list.add(ele);

        subset(arr, idx + 1, list);

        list.remove(list.size() - 1);
        subset(arr, idx + 1, list);

    }

    public static void permutation(int arr[], List<Integer> list, boolean used[]) {

        if (arr.length == list.size()) {
            System.out.println(list);
            return;
        }

        for (int i = 0; i < arr.length; i++) {

            if (used[i] || i > 0 && used[i - 1] == true && arr[i] == arr[i - 1]) {
                continue;
            }
            ;

            int ele = arr[i];
            list.add(ele);

            used[i] = true;
            permutation(arr, list, used);
            list.remove(list.size() - 1);
            used[i] = false;

        }

        // combination sum

    }

    public static void combinationSum(int arr[], int target, int idx, int total, List<Integer> list) {

        if (total > target || idx == arr.length) {
            return;
        }
        if (total == target) {
            System.out.println(list);
            return;
        }

        int ele = arr[idx];
        list.add(ele);

        combinationSum(arr, target, idx+1, total + ele, list);
        list.remove(list.size() - 1);
        combinationSum(arr, target, idx + 1, total, list);
    }


    public static boolean isSafe(char board[][], int row, int col) {

        for(int i=row-1; i>= 0; i--) {
            if(board[i][col] == 'Q') {
                return  false;
            }
        }


        for(int i=row-1, j=col-1; i>= 0 && j>= 0 ; i--, j--) {
            if(board[i][j] == 'Q') {
                return false;
            }
        }

        for(int i=row-1, j=col+1; i>=0 && j < board.length; i--, j++) {
            if(board[i][j] == 'Q') {
                return false;
            }
        }

        return true;
    }

    // nQueen 

    static List<List<String>> ans = new ArrayList<>();

    public static void nQueen(char board[][], int row) {

        if(row == board.length) {

            List<String> list = new ArrayList<>();

            for(char[] num : board) {
                list.add(new String(num));
            }

            ans.add(list);
            return;
        }



        for(int i=0; i<board.length; i++) {
            if(isSafe(board, row, i)) {
                board[row][i] = 'Q';

                nQueen(board, row+1);

                board[row][i] = '.';
            }
        }
    }


    // rat in maze


    public static void ratInMaze(int [][]maze, int x, int y, String path) {

        int n = maze.length;
        int m = maze[0].length;

        if(x < 0 || y < 0 || x >= n || y >= m || maze[x][y] == 0|| maze[x][y] == -1) {
            return;
        }

        if(x == n-1 && y == m-1) {
            System.out.println(path);
            return;
        }


        maze[x][y] = -1;

        ratInMaze(maze, x+1, y, path+"D");    
        ratInMaze(maze, x-1, y, path+"U");
        ratInMaze(maze, x, y-1, path+"L");
        ratInMaze(maze, x, y+1, path+"R"); 
        
        maze[x][y] = 1;

    }


    public static int gridWay(int n, int m, int x, int y) {

        if(x == n-1  || y == m-1 ) {
            return 1;
        }

        int w1 = gridWay(n, m, x+1, y);
        int w2 = gridWay(n, m, x, y+1);

        return w1+w2;
    }
 

    // keypad letter combination

    static String[] letter = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs" ,"tuv" ,"wxyz"};

   static StringBuilder str = new StringBuilder("");

    public static void letterCombination(int idx, String digit) {

        if(idx == digit.length()) {
            System.out.println(str);
            return;
        }

   
        String letters =  letter[digit.charAt(idx)-'0'];

        for(char ch : letters.toCharArray()) {
            str.append(ch);

            letterCombination(idx+1, digit);

            str.deleteCharAt(str.length()-1);
        }



   }

   public static void combination(int arr[], int target, int idx, List<Integer> list) {


    if(target == 0) {
        System.out.println(list);
        return;
    }

    if(target < 0 || idx == arr.length) {
        return;
    }


    int ele = arr[idx];

    list.add(ele);

    combination(arr, target-ele, idx+1, list);
    list.remove(list.size()-1);

    combination(arr, target, idx+1, list);

   }


   public static void permutation(int arr[], int idx, List<Integer> list,boolean used[]) {

    Arrays.sort(arr);

    if(list.size() == arr.length ) {
        System.out.println(list);
        return;

    }

    if( idx == arr.length) {
        return;
    }

    for(int i=0; i<arr.length; i++) {
        if(used[i] || i > 0 && used[i-1] == true && arr[i] == arr[i-1] ) { continue;}

        list.add(arr[i]);

        used[i] = true;
        permutation(arr, idx+1, list, used);
        list.remove(list.size()-1);
        used[i] = false;
        
        permutation(arr, idx+1, list, used);
    }
   }


   public static void ratInMaze2(int maze[][], int x, int y, String path) {

    int n = maze.length;
    int m = maze[0].length;

     if(x == n-1 &&  y == m-1) {
        System.out.println(path);
        return;
    }


    if(x < 0 || y < 0 || x == n || y == m || maze[x][y] == 0 || maze[x][y] == -1) {
        return;
    }

    maze[x][y] = -1;
   
    ratInMaze2(maze, x+1, y, path+"D");
    ratInMaze2(maze, x, y+1, path+"R");
    ratInMaze2(maze, x-1, y, path+"U");
    ratInMaze2(maze, x, y-1, path+"L");

    maze[x][y] = 1;



   }



public static void letterCombinations (String digits, StringBuilder comb, int idx) {

    if(idx == digits.length()) {
        System.out.println(comb);
        return;
    }

    char index = digits.charAt(idx);  

    String letters = letter[index-'0'];

    for( char ch : letters.toCharArray()) {
        comb.append(ch);

        letterCombinations(digits, comb, idx+1);

        comb.deleteCharAt(comb.length()-1);

    }
}




public static void combination2(int arr[],int target, int idx, List<Integer> list) {

    if(target == 0) {
        System.out.println(list);
        return ;
    }

    if(idx  ==arr.length) return;

    list.add(arr[idx]);
    combination2(arr, target-arr[idx], idx+1, list);
    list.remove(list.size()-1);

    combination2(arr, target, idx+1, list);


}

    public static void main(String args[]) {
        int arr[] = {1,2,1,2};

        // int maze[][] = {
        //     {1,0,0,0},
        //     {1,0,0,0},
        //     {1,1,0,0},
        //     {0,1,1,1}
        // };
      
        combination2(arr, 4, 0, new ArrayList<>());
        // permutation(arr, 0, new ArrayList<>(), new boolean[arr.length]);

        // ratInMaze2(maze, 0, 0, "");

        // letterCombinations("25", new StringBuilder(""), 0);

    }
}
