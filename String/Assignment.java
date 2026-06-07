package String;

// import java.util.*;

public class Assignment {

    public static void countVowels(String str) {
        int count = 0;
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                count++;
            }
        }

        System.out.println("There are " + count + " vowels in this string!");
    }

    public static boolean anagrams(String str1, String str2) {   // O(n + m) 
        if (str1.length() != str2.length()) {
            return false;
        }

        char freq[] = new char[26];

        for (int i = 0; i < str1.length(); i++) {
            freq[str1.charAt(i) - 'a']++;
        }

        for (int i = 0; i < str1.length(); i++) {
            freq[str2.charAt(i) - 'a']--;
        }

        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                return false;
            }
        }

        return true;

    }



    public static void main(String args[]) {
       

    }
}
