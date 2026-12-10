package app;

public class Tools {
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
