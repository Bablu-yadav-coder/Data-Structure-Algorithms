package Stack;

import java.util.*;

public class Parentheses {

    public static boolean validParenthese(String str) {

        Stack<Character> s = new Stack<>();

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (ch == '[' || ch == '{' || ch == '(') {
                s.push(ch);
            } else {

                if (s.isEmpty()) {
                    return false;
                }

                if ((s.peek() == '{' && ch == '}')
                        || (s.peek() == '[' && ch == ']')
                        || (s.peek() == '(' && ch == ')')) {
                    s.pop();
                } else {
                    return false;
                }

            }
        }

        if (s.isEmpty()) {
            return true;
        } else {
            return false;
        }
    }

    // duplicate paretheses

    public static boolean duplicateParentheses(String str) {

        Stack<Character> s = new Stack<>();

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (ch != ')') {
                s.push(ch);
            } else {
                int count = 0;

                while (s.peek() != '(') {

                    s.pop();
                    count++;
                }

                if (count < 1) {
                    return true;
                } else {
                    s.pop();
                }
            }
        }

        return false;
    }

    public static void main(String ages[]) {

        String str = "((a+b)+(2+5))";

        boolean isValid = duplicateParentheses(str);

        if (isValid) {
            System.out.println("This expression has duplicate parentheses!");
        } else {
            System.out.println("This expression does not have duplicate parentheses!");

        }

    }
}
