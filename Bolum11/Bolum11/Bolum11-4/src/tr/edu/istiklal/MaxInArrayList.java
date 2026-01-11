package tr.edu.istiklal;

import java.util.ArrayList;

public class MaxInArrayList {

    public static Integer max(ArrayList<Integer> list) {
       Integer max = list.get(0);
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) > max) {
                max = list.get(i);
            }
        }
        return max;
    }
}
