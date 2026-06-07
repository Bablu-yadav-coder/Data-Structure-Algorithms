package Backtracting;

public class Grid {

    // time complexity == O(2^(n+m));

    public static int gridWays(int i, int j, int n, int m) {

        if (i == n - 1 && j == m - 1) {
            return 1;
        } else if (i == n || j == m) {
            return 0;
        }
        int w1 = gridWays(i + 1, j, n, m);
        int w2 = gridWays(i, j + 1, n, m);

        return w1 + w2;

    }

    // calculate total no. of ways of a grid

    public static int fact(int n) {
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }

        return fact;
    }

    public static void totalGridWay(int n, int m) {

        int totalWay = fact((n - 1) + (m - 1)) / (fact(n - 1) * fact(m - 1));

        System.out.println("total no. of ways of a grid : " + totalWay);
    }

    public static void main(String[] args) {
        int n = 4, m = 3;

        totalGridWay(n, m);
        // int totalWays = gridWays(0, 0, n, m);

        // System.out.println(totalWays);
    }
}