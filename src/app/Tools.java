package app;

import java.util.ArrayList;

public class Tools {
    public String removePrefix (String s, String prefix) {
        if (s != null && prefix != null && s.startsWith(prefix)) {
            return s.substring(prefix.length());
        }
        return s;
    }

    public static boolean isUnique(int[] l) {
        ArrayList<Integer> were = new ArrayList<>();
        for (int e : l) {
            if (eqAny(were.stream().mapToInt(Integer::intValue).toArray(), e)) {
                return false;
            }
            were.add(e);
        }
        return true;
    }
    private Tools() {
    }

    public static boolean eqAny(int[] list, int n) {
        for (int e : list) {
            if (e == n) return true;
        }
        return false;
    }
    public static int countMatch(int[] l1, int[] l2) {
        int ret = 0;
        for (int e : l1) {
            if (eqAny(l2, e)) ret++;
        }
        return ret;
    }
    public static void printList(int[] l) {
        for (int e : l) {
            System.out.print(e + " ");
        }
    }
}
