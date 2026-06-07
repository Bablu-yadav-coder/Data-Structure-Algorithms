package Recursion;

public class revise {


    public static int countSubStr(String str, int si, int ei) {

        if(si == str.length()) {
            return 0;
        }

        int count = count(str, si, ei);

        return count + countSubStr(str, si+1, ei+1);
    }


    public static  int count(String str, int si, int ei) {

        if(ei == str.length()) {
            return 0;
        }

        int countstr = 0;


        if(str.charAt(ei) == str.charAt(si)) {
            countstr++;
        }
    
        return  countstr+ count(str, si, ei+1);
        
     }


     public static String reverseStr(String str, int idx , StringBuilder newStr) {

        if(str.length() == idx) {
            return "" ;
        }

        reverseStr(str, idx+1, newStr);
        newStr.append(str.charAt(idx));

        System.out.println(str.charAt(idx));
        
        return newStr.toString();
     }
     public static void main(String[] args) {


    //    int n =countSubStr("aba", 0,0);
    //    System.out.println(n);


    String str = reverseStr("abcd", 0, new StringBuilder(""));

    System.out.println(str);
    }
}
