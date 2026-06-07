package ArrayList;

import java.util.*;
import java.util.Collections;

public class Main {

    public static void pairSum(List<Integer> list, int target) {

        int bp = -1; // break pointer
        int n = list.size();

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) > list.get(i + 1)) {
                bp = i;
                break;
            }
        }

        int lp = bp + 1;
        int rp = bp;

        while (lp != rp) {

            if (list.get(rp) + list.get(lp) == target) {
                System.out.println("index : " + lp + "  : " + rp);
                break;
            } else if (list.get(rp) + list.get(lp) > target) {

                rp = (n + rp - 1) % n;

            } else {
                lp = lp + 1 % n;
            }
        }
    }

    public static void main(String[] args) {

        List<Integer> list = new ArrayList<>();

        list.add(2);
        list.add(1);
        list.add(5);
        list.add(9);
        list.add(8);
        list.add(6);


        System.out.println(list);


        System.out.println(list.toArray());
        

        Collections.sort(list, Collections.reverseOrder());
        System.out.println(list);

    }
}