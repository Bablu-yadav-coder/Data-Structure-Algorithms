package Backtracting;

public class Permutation {
    public static void findPermutaion(String str, String ans) {
        if(str.isEmpty()) {
            System.out.println(ans);
            return;
        }
        // kaam

        for(int i=0; i<str.length(); i++) {
            char currChar = str.charAt(i);
            String newStr = str.substring(0, i) + str.substring(i+1);
            findPermutaion(newStr, ans+currChar);
        }
    }

    public static void main(String args[]) {
        findPermutaion("abc", "");
    }
}
