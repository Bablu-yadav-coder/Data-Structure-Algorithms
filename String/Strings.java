package String;

// import java.util.*;

public class Strings {

    public static void printCharacter(String name) {
        for (int i = 0; i < name.length(); i++) {
            System.out.print(name.charAt(i) + "-> ");
        }
    }

    // check String is a palindrome

    public static boolean palindrome(String str) {

        for (int i = 0; i < str.length() / 2; i++) {
            if (str.charAt(i) != str.charAt(str.length() - i - 1)) {
                return false;
            }
        }
        return true;
    }

    // find shortest path to reach destination
    // direction (E,W,N,S);

    public static float shortestPath(String path) {

        int x = 0;
        int y = 0;

        for (int i = 0; i < path.length(); i++) {
            char dir = path.charAt(i);
            if (dir == 'E') {
                x++;
            } else if (dir == 'W') {
                x--;
            } else if (dir == 'N') {
                y++;
            } else if (dir == 'S') {
                y--;
            } else {
                return -1;
            }
        }

        int x2 = x * x; // x2 = x^2;
        int y2 = y * y;

        return (float) Math.sqrt(x2 + y2);
    }

    // we cannot pass a string array as a argument 
    public static void printLargestString(String str[]) {
        String largestString = str[0];
        for (int i = 1; i < str.length; i++) {
            if (largestString.compareTo(str[i]) <= 0) {
                largestString = str[i];
            }
        }

        System.out.println("Largest String is : " + largestString);
    }


    // convert  1st letter to uppercase of each word

    public static void toUppercase(String str) {
        StringBuilder sb = new StringBuilder("");

        sb.append(Character.toUpperCase(str.charAt(0)));

        for(int i=1; i<str.length(); i++) {

            if(str.charAt(i) == ' ') {
                sb.append(str.charAt(i));
                i++;
                sb.append(Character.toUpperCase(str.charAt(i)));
            } else {
                sb.append(str.charAt(i));
            }

            
        }

        System.out.println(sb);
    }


    public static String compress(String str) {
        StringBuilder  newStr = new StringBuilder("");

        for(int i=0; i<str.length(); i++) {
            Integer count = 1;

            while(i < str.length()-1 && str.charAt(i) == str.charAt(i+1)) {
                count++;
                i++;
            }

            newStr.append(str.charAt(i));

            if(count > 1) {
                newStr.append(count.toString());
            }
        }

        return newStr.toString();
    }



    public static void main(String[] args) {
        String str = "aaaa";

        System.out.println(compress(str));
        
        
    }
}
