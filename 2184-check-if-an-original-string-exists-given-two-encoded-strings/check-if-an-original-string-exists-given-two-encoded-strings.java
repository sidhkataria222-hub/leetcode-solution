
import java.util.*;

class Solution {

    Set<Long> failed = new HashSet<>();
    int m;

    public boolean possiblyEquals(String s1, String s2) {
        m = s2.length();
        return dfs(s1, s2, 0, 0, 0);
    }

    boolean dfs(String s1, String s2, int i, int j, int diff) {

        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        long key = ((long) i * (m + 1) + j) * 40001L
                   + diff + 20000;

        if (failed.contains(key)) {
            return false;
        }

        // Parse numbers from s1
        int num = 0;

        for (int k = i; k < Math.min(i + 3, s1.length()); k++) {
            char c = s1.charAt(k);

            if (!Character.isDigit(c)) break;

            num = num * 10 + (c - '0');

            if (dfs(s1, s2, k + 1, j, diff + num)) {
                return true;
            }
        }

        // Parse numbers from s2
        num = 0;

        for (int k = j; k < Math.min(j + 3, s2.length()); k++) {
            char c = s2.charAt(k);

            if (!Character.isDigit(c)) break;

            num = num * 10 + (c - '0');

            if (dfs(s1, s2, i, k + 1, diff - num)) {
                return true;
            }
        }

        // Extra characters represented by s1 numbers
        if (diff > 0 && j < s2.length()
                && Character.isLetter(s2.charAt(j))) {

            if (dfs(s1, s2, i, j + 1, diff - 1)) {
                return true;
            }
        }

        // Extra characters represented by s2 numbers
        if (diff < 0 && i < s1.length()
                && Character.isLetter(s1.charAt(i))) {

            if (dfs(s1, s2, i + 1, j, diff + 1)) {
                return true;
            }
        }

        // Both characters must match
        if (diff == 0 && i < s1.length() && j < s2.length()
                && Character.isLetter(s1.charAt(i))
                && Character.isLetter(s2.charAt(j))
                && s1.charAt(i) == s2.charAt(j)) {

            if (dfs(s1, s2, i + 1, j + 1, 0)) {
                return true;
            }
        }

        failed.add(key);
        return false;
    }
}
