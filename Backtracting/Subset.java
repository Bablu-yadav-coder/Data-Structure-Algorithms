package Backtracting;

public class Subset {

    public static void findSubset(String str, int i, String ans) {

        if(i == str.length()) {
            System.out.println(ans);
            return;
        }

        // if choice is yes  add char in the answer

        findSubset(str, i+1, ans+str.charAt(i));
        //  no
        findSubset(str, i+1, ans);
    }
    public static void main(String args[]) {
        findSubset("abc", 0, "");
    } 
}
