package Array;

import java.util.*;

public class Array2D {

    public static void search(int matrix[][], int key) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (matrix[i][j] == key) {
                    System.out.println("Found at cell (" + i + "," + j + ")");
                    return;
                }
            }
        }

        System.out.println("Not Found!");
    }

    public static void findMin(int matrix[][]) {
        int mini = Integer.MIN_VALUE;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                mini = Math.max(matrix[i][j], mini);
            }
        }

        System.out.println("Maximum element is : " + mini);
    }

    public static boolean isSorted(int matrix[][]) {
        for (int i = 0; i < matrix.length - 1; i++) {
            for (int j = 0; j < matrix[0].length - 1; j++) {
                if (matrix[i][j] > matrix[i + 1][j + 1]) {
                    return false;
                }
            }
        }

        return true;
    }

    public static void spiralMatrix(int matrix[][]) {
        int start = 0;
        int end = matrix.length - 1;
        int startCol = 0;
        int endCol = matrix[0].length - 1;

        while (start <= end) {
            for (int i = startCol; i <= endCol; i++) {
                System.out.print(matrix[start][i] + " ");
            }

            for (int i = start + 1; i <= end; i++) {
                System.out.print(matrix[i][endCol] + " ");
            }

            for (int i = endCol - 1; i >= startCol; i--) {
                if (start == end) {
                    break;
                }
                System.out.print(matrix[end][i] + " ");
            }

            for (int i = end - 1; i >= start; i--) {
                if (startCol == endCol) {
                    break;
                }
                System.out.print(matrix[i][startCol] + " ");
            }

            start++;
            startCol++;
            end--;
            endCol--;
        }
    }

    // diagonal sum

    public static void digonalSum(int matrix[][]) {

        if (matrix.length != matrix[0].length) {
            return;
        }

        int sum = 0;

        // for(int i=0; i<matrix.length; i++) {
        // for(int j=0; j<matrix[0].length; j++) {
        // if(i == j) {
        // sum += matrix[i][j];
        // } else if( i+j == matrix.length-1) {
        // sum += matrix[i][j];
        // }
        // }
        // }

        // optimized approach

        for (int i = 0; i < matrix.length; i++) {
            sum += matrix[i][i];

            int j = matrix.length - i - 1;
            if (i != j) {
                sum += matrix[i][j];
            }
        }
        System.out.println(sum);
    }

    // search element in sorted matrix row and col wise

    public static void searchElement(int matrix[][], int target) {

        // for(int i=0; i<matrix.length; i++) { // O(n^2)
        // for(int j=0; j<matrix[0].length; j++) {
        // if(matrix[i][j] == target) {
        // System.out.println("Found at cell(" + i +","+ j+ ")");
        // }
        // }
        // }

        // int i = matrix.length - 1;
        // int j = 0;

        // while (i >= 0 && j < matrix[0].length) {
        // if (matrix[i][j] == target) {
        // System.out.println("Found at cell(" + i +","+ j+ ")");
        // return;
        // } else if (target < matrix[i][j]) {
        // i--;
        // } else {
        // j++;
        // }
        // }

        int i = 0;
        int j = matrix[0].length - 1;

        while (j >= 0 && i < matrix.length) {
            if (target == matrix[i][j]) {
                System.out.println("Element found at cell : " + i + ", " + j);
                return;
            } else if (target < matrix[i][j]) {
                j--;
            } else {
                i++;
            }
        }

        System.out.println("Not found!");

    }

    public static void main(String[] args) {

        // two dimentional array

        Scanner sc = new Scanner(System.in);
        int matrix[][] = new int[4][4];
        int n = matrix.length, m = matrix[0].length;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        sc.close();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        searchElement(matrix, 13);
    }
}
