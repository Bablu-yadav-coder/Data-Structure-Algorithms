package Functions;

// import java.util.Scanner;

public class Function {
    public static int calculateSum(int num1, int num2) {
        int sum = num1 + num2;
       return sum;
    }


    public static int factorial(int n) {
        int fact = 1;
        for(int i=1; i<=n; i++) {
            fact = fact * i;
        }
        return fact;
    }

    public static void main(String args[]) {
        int n = 10;
        int r = 2;
       
        int binomial_cofficient = factorial(n)/ ( factorial(r) * factorial(n-r) );

        System.out.println(binomial_cofficient);
    }
}