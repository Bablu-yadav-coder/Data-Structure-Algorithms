package Recursion;   // 13/07/25
// import java.util.*;

public class Recursion {
    // tiling problems
    
    public static int tilingProblem(int n) {   // n --> length of floor

        // base case
        if(n==0 || n==1) {
            return 1;
        }
        // kaam

        // vertical  choice
        int vertical = tilingProblem(n-1);
        // horizontal choice
        int horizontal = tilingProblem(n-2);

        int totalWays = vertical + horizontal;

        return totalWays;
    }


    // remove duplicates letters from a string

    public static String removeDuplicates(String str, StringBuilder newStr, int idx, boolean chars[]) {

        if(idx == str.length()) {
            return newStr.toString();
        }

        char currChar = str.charAt(idx);

        if(chars[currChar - 'a'] == true) {
            removeDuplicates(str, newStr, idx+1, chars);
        } else {
            chars[currChar - 'a'] = true;
            newStr.append(currChar);
            removeDuplicates(str, newStr, idx+1, chars);
        }

        return newStr.toString();
    }


    // friends pairing problems

    public static int friendsPair(int n) {
        // base case
        if(n==1 || n == 2) {
            return n;
        }
        // single
        int single = friendsPair(n-1);

        System.out.println("single : "+ single);
        // pairs

        int pairs = (n-1) * friendsPair(n-2);
        System.out.println("Pairs : "+ pairs);
        return single + pairs;
    }

    // binary  sTRINGS PROBLEM for consicutive ones

        public static void binaryString(int n, int lastPlace, String str) {
            if(n==0) {
                System.out.println(str);
                return;
            }
            binaryString(n-1, 0, str+"0");
            if(lastPlace == 0) {
                binaryString(n-1, 1, str+"1");
            }
        }


        // for consecutive zeros

        public static void binaryStr(int n, int lastPlace, String str) {
            if(n == 0) {
                System.out.println(str);
                return;
            }

            binaryStr(n-1, 1, str+"1");
            if(lastPlace == 1) {
                binaryStr(n-1, 0, str+"0");
            }
        }
    public static void main(String args[]) {

    //     String str = "appnnacollege";
    //    String newStr = removeDuplicates(str,new StringBuilder(""), 0, new boolean[26]);

    //     char ch[] = newStr.toCharArray();
       
    //     Arrays.sort(ch);

    //     String s = new String(ch);

    //     System.out.println(s);
    //     System.out.println(newStr);

    System.out.println(friendsPair(4));
    }
}
