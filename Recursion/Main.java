package Recursion;    // 12/08/2025

public class Main {
    public static void printDec(int n) {
        if(n==0) {
            return;
        }
        printDec(n-1);
        System.out.println(n);
    }


    // print numbers in increasing order

    public static void printInc(int n) {
        if(n==0) {
            return;
        }
        printInc(n-1);
        System.out.print(n +  " ");
    }

    // calculate factorial 

    public static int fact(int n) {
        if(n==0) {
            return 1;
        }
        return n * fact(n-1);
         
    }

    // print sum of natural numbers

    public static int sumNum(int n) {

        if(n==1) {
            return 1;
        }
        int sum = n + sumNum(n-1);
        return sum;
    }

    // print nth fibonacci numbers 

    public static int fibonacci(int n) {
        if(n == 1 || n== 0 ) {
            return n;
        }
        return fibonacci(n-1) + fibonacci(n-2);
    }


    // check given array os sorted or not

    public static boolean isSorted(int arr[], int i) {
        if(i== arr.length-1) {
            return true;
        }
        if(arr[i] > arr[i+1]) {
            return false;
        }
        return isSorted(arr, i+1);
    }

    // find first occurance of an ele in a array

    public static int firstOccurance(int arr[], int key, int i) {
        if(i == arr.length) {
            return -1;
        }
        if(arr[i] == key) {
            return i;
        }
        return firstOccurance(arr, key, i+1);
    }
    // last Occurance 
    public static int lastOccurance(int arr[], int key, int i) {
        if(i == arr.length) {
            return -1;
        }
        int isFound = lastOccurance(arr, key, i+1);

        if(isFound == -1 && arr[i] == key) {
            return i;
        }

        return isFound;
    }





    // calculate the x to the power n

    public static int power(int x, int n) {  // TC O(n)

        if (n ==0) {
            return 1;
        }
        int pow = x * power(x, n-1);

        return pow;
    }


    // optimized power funtion

    public static int optimizedPower(int x, int n) {  

        if(n==0) {
            return 1;
        }
        int halfSqure = optimizedPower(x, n/2);
        int halfSqurePw = halfSqure * halfSqure;

        if(n % 2 != 0) {
            halfSqurePw = x * halfSqurePw;
        }

        return halfSqurePw;
    }
    public static void main(String args[]) {
    //    int arr[] = {-2,3,-1,0,1,2,3,5,3,4,8,};
       
       System.out.println(optimizedPower( 5, 5));
    }
}
