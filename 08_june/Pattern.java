
public class Pattern {

    public static void tringle(int n) {
        for(int i=1; i<=n; i++) {
            for(int j=1; j<=i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void charPattern(int n) {
        char ch=65;
        for(int i=n; i>=0; i--) {
            
            for( int j=0; j<=i; ch++, j++) {
                System.out.print(ch + " ");
            }

            System.out.println();
         }
    }

    public static void pyramid(int n) {
        for(int i=0; i<=n; i++) {
            for(int j=0; j<n-i; j++) {
                System.out.print(" ");
            }
            for(int k=0; k<=i; k++) {
                System.out.print("*");
            }

            for(int j=1; j<=i; j++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }

    public static void reverseTringle(int n) {
        for(int i=0; i<=n; i++) {
            for(int j=0;  j<=n-i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static int[] reverseArray(int arr[]) {
        int newArr [] = new int[arr.length];
        for(int i=0; i<arr.length; i++) {
            newArr[i] = arr[arr.length-i-1];
        }

        return newArr;
    }

    public static void printArr(int arr[]) {
        for(int i=0; i<arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static void swap(int a, int b) {
        int temp = a;
        a = b;
        b = temp;
    }


    public static void main (String args[]) {    
        // int arr[] = {1,2,3,4,5};

        // tringle(n);
        // pyramid(n);
        // charPattern(n);

        // System.out.println("Origin array : ");
        // printArr(arr);
        // arr = reverseArray(arr);
        // System.out.println("\nReversed array : ");
        // printArr(arr);


        int a = 2;
        int b = 3;
        swap(a, b);

        System.out.println(a + ", "+ b);

   

        

        
    } 
}
