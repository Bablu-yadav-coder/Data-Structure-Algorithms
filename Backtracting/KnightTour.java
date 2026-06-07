package Backtracting;

public class KnightTour {

    public static void printMatrix(int matrix[][]) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix.length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    static int k = 1;

    public static void knightTour(int matrix[][], int i, int j) {
        int n = matrix.length;
        if (i < 0 || j < 0 || i >= n || j >= n) {
            return;
        }

        if (matrix[i][j] != 0) {
            return;
        }

        matrix[i][j] = k++;

        knightTour(matrix, i + 2, j + 1);
        knightTour(matrix, i + 2, j - 1);
        knightTour(matrix, i - 2, j + 1);
        knightTour(matrix, i - 2, j - 1);

        knightTour(matrix, i + 1, j + 2);
        knightTour(matrix, i + 1, j - 2);
        knightTour(matrix, i - 1, j + 2);
        knightTour(matrix, i - 1, j - 2);

    }

    public static void main(String args[]) {
        int matrix[][] = new int[5][5];

        knightTour(matrix, 0, 0);
        printMatrix(matrix);
    }
}
