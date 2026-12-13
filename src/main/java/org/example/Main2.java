package org.example;
import java.util.*;

public class Main2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), q = sc.nextInt();
        int[] init = new int[n];
        for (int i = 0; i < n; i++) init[i] = sc.nextInt();

        SortedArray sa = new SortedArray(init);
        StringBuilder out = new StringBuilder();

        while (q-- > 0) {
            String cmd = sc.next();
            switch (cmd) {
                case "ADD": sa.add(sc.nextInt()); break;
                case "CONTAINS": out.append(sa.contains(sc.nextInt()) ? "YES\n" : "NO\n"); break;
                case "REMOVE": sa.remove(sc.nextInt()); break;
                case "COUNT_RANGE": out.append(sa.countRange(sc.nextInt(), sc.nextInt())).append("\n"); break;
                case "PRINT": out.append(sa).append("\n"); break;
            }
        }
        System.out.print(out);
    }
}

class SortedArray {
    private final List<Integer> list = new ArrayList<>();

    public SortedArray(int[] arr) {
        for (int x : arr) list.add(x);
        Collections.sort(list);
    }

    public void add(int x) {
        int pos = Collections.binarySearch(list, x);
        if (pos < 0) pos = -pos - 1;
        list.add(pos, x);
    }

    public boolean contains(int x) {
        return Collections.binarySearch(list, x) >= 0;
    }

    public void remove(int x) {
        int pos = Collections.binarySearch(list, x);
        if (pos >= 0) list.remove(pos);
    }

    public int countRange(int l, int r) {
        int left = lowerBound(l);
        int right = upperBound(r);
        return right - left;
    }

    private int lowerBound(int x) {
        int lo = 0, hi = list.size();
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (list.get(mid) < x) lo = mid + 1; else hi = mid;
        }
        return lo;
    }

    private int upperBound(int x) {
        int lo = 0, hi = list.size();
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (list.get(mid) <= x) lo = mid + 1; else hi = mid;
        }
        return lo;
    }

    @Override
    public String toString() {
        return list.toString().replaceAll("[\\[\\],]", "");
    }
}