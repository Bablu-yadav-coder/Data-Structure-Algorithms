package Stack;

import java.util.Stack;

public class SimplifyStr {

    public static String simplify(String path) {

        Stack<StringBuilder> s = new Stack<>();

        StringBuilder ans  = new StringBuilder("/");


        for(int i=0; i<path.length(); i++) {
            StringBuilder dir = new StringBuilder(""); 


            while(i < path.length() && path.charAt(i) == '/') {
                i++;
            }

            while(i < path.length() && path.charAt(i) != '/') {
               dir.append(path.charAt(i));
               i++;
            }


            if(dir.toString().equals("..") == true) {
              if(!s.isEmpty())  s.pop();
              dir = new StringBuilder();
            }

            else {
                 s.push(dir);

            }
           

        }



         Stack<StringBuilder> s2 = new Stack<>();

            while(!s.isEmpty()) {
                s2.push(s.pop());
            }


            while(!s2.isEmpty()) {

                if(s2.size() != 1) {
                    String str = s2.pop().toString();
                    ans.append(str + "/");
                } else {
                    ans.append(s2.pop());
                }
            }

        return ans.toString();
    }
 
    

    public static void main (String args[]) {

        String path = "/bablu/yadav/ydda/../yadav///..//yadav/..";

        String newPath = simplify(path);

        System.out.println(newPath);



    }

}
