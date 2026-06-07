package Recursion;   // 14/08/2025

public class Assignment {
    
    // find all occurance of a key(element) in  a  array

    public static void findAllOccurance(int arr[], int i, int key) {

        if(i == arr.length) {
            return;
        }

        if(arr[i] == key) {
            System.out.print(i + " ");
        }

        findAllOccurance(arr, i+1, key);
    }

    // convert a given number to  a string

    static String digits[] = {"zero", "one", "two", "three", "four", "five","six", "seven","eight", "nine"};
    
    public static void convertNumToString(int n) {
        if(n==0) {
            return;
        }
        int lastdigit = n % 10;
        convertNumToString(n/10);

        System.out.print(digits[lastdigit] + " ");

    }


    // find length of a string using recursion]

    static int idx;
    public static int strLength(String str, int i ) {
        if(i == str.length()) {
            // System.out.println(i);
            idx = i;
            return 0;
            
        } 
        
        strLength(str, i+1);
        
        return idx;
        
    }

    // count subString that start and end with same character

    public static int subString(String str, int start){
        if(start == str.length()) {   // base case
            return 0;
        }

        int count =  countSubStr(str,  start,  start);   // fix to the starting index for substring

        return count + subString(str, start+1);   // count current starting substr  + next subString(start + 1)
    }

    public static int countSubStr(String str, int start, int end) {
        if(end == str.length()) {  // base case
            return 0;
        }
       int count;
        if(str.charAt(start) == str.charAt(end))   {
             System.out.println(str.substring(start, end+1));
             count = 1;
        }  else {
            count  = 0;
        }   // if substr found the we count 1 else 0

        return count + countSubStr(str, start, end+1);   // count current substr + next substr(recursively, End + 1)
    }


    // tower of hanoi


    public static void towerOfHanoi(int n, String source, String helper, String desti) {

        if(n==1) {
            System.out.println("Tranfer disk from " + source +" to " + desti);
            return;
        }

        towerOfHanoi(n-1, source, desti, helper);

        System.out.println("Tranfer disk from " + source +" to " + desti);

        towerOfHanoi(n-1, helper, source, desti);

        return;
    }
     

    public static int[] plusOne(int digits[]) {
        StringBuilder str = new StringBuilder("");

        for(int i=0; i<digits.length; i++) {
            str.append(digits[i]);
        }

        int num = Integer.parseInt(str.toString());
        num = num + 1;

        String newStr = Integer.toString(num);
        int Arr[] = new int[newStr.length()];

        for(int i=0; i<newStr.length(); i++) {
            Arr[i] = newStr.charAt(i) - '0';
        }

        return Arr;
    }
     

    public static void main(String args[]) {
      int digits[] = {9};

      int arr[] = plusOne(digits);

      for(int i=0; i<arr.length; i++) {
        System.out.print(arr[i] + " ");
      }
    }
}
