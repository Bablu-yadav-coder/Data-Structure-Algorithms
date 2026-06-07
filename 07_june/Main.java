import java.util.*;

public class Main {
    // loops

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();

        sc.close();
        // for(int i=1; i<=n; i++) {
        //     if(i % 2 == 0 ) {
        //         System.out.println(i + " is a even number!");
        //     }
        // }


        // print sum of natural number
        
        // int i = n;
        // int sum = 0;
        // while(i >= 0) {
        //     sum = sum + i;
        //     i--;
        // }
        // System.out.println("Sum of " + n + " : " + sum);


        // calculate fractorial of a number

        
        // int i = n;
        // int fact = 1;
        // while(i >= 1) {
        //     fact *= i;
        //     i--;
        // }
        // System.out.println("Factorial of " + n + " : " + fact);



        // reverse a number

        // int num = n;
        // int reverse = 0;
        // while( num > 0) {
        //     int lastDigit = num % 10;
        //     reverse = reverse * 10 + lastDigit;
        //     num /= 10;
        // }
        // System.out.println("reverse of " + n + " : " + reverse);

        int i = 0;
        do {
            if(i == 5) {
                i++;
                continue;
            } else {
                System.out.println(i);
            }
            i++;
        } while(i < n);

        // for(int i=0; i<=n; i++) {
        //     if(i %2 ==0 ) {
        //         continue;
        //     }
        //     System.out.println(i);
        // }
        // int i =1;
        // while(i <= n) {
        //     if(i %2 ==0 ) {
        //         i++;
        //         continue;
        //     }
        //     System.out.println(i);
        //     i++;
        // }
    } 
}
