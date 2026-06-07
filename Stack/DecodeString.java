package Stack;

import java.util.*;

public class DecodeString {

    public static String decodeStr(String s) {

        Stack<String> str = new Stack<>();
        Stack<Integer> num = new Stack<>();

        String s1 = "";
        int count = 0;

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (ch >= '0' && ch <= '9') {
                count = count * 10 + (ch - '0');


            } else if (ch == '[') {

                str.push(s1);
                num.push(count);

                count = 0;
                s1 = "";

            } else if (ch == ']') {

                String s2 = str.pop();
                int n = num.pop();


                StringBuilder res = new StringBuilder();

                res.append(s2);

                for (int j = 0; j < n; j++) {
                    res.append(s1);
                }

                s1 = res.toString();

            } else {
                s1 += s.charAt(i);
            }

        }


        return s1;

    }

    public static void main(String[] args) {
        String str = "3[2[a]c]";

        System.out.println(decodeStr(str));
    }
}