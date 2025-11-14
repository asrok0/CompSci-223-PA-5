import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.TreeMap;
import java.util.TreeSet;

public class SetsAndMaps {

    public static void bstSort(char[] arr, int len) {

        Arrays.sort(arr);

    } // End bstSort()

    public static ArrayList<String> intersection(ArrayList<String> arg1, ArrayList<String> arg2) {

        HashMap<String, Integer> map1 = new HashMap<>();
        for (String s : arg1) {
            map1.put(s, map1.getOrDefault(s, 0) + 1);
        }

        HashMap<String, Integer> map2 = new HashMap<>();
        for (String s : arg2) {
            map2.put(s, map2.getOrDefault(s, 0) + 1);
        }

        ArrayList<String> result = new ArrayList<>();
        for (String s : map1.keySet()) {
            if (map2.containsKey(s)) {
                int count = Math.min(map1.get(s), map2.get(s));

                for (int i = 0; i < count; i++) {
                    result.add(s);
                }
            }
        }

        return result;
    }   //End intersection()
}