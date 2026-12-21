import java.util.*;

class Solution {

    String s1, s2;
    Set<String> visited = new HashSet<>();

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;

        return solve(0, 0, 0);
    }

    boolean solve(int i, int j, int diff) {

        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        String key = i + "," + j + "," + diff;

        if (visited.contains(key)) {
            return false;
        }

        // Numbers in first string
        int num = 0;

        for (int k = i; k < s1.length() && k < i + 3; k++) {

            if (!Character.isDigit(s1.charAt(k))) {
                break;
            }

            num = num * 10 + (s1.charAt(k) - '0');

            if (solve(k + 1, j, diff + num)) {
                return true;
            }
        }

        // Numbers in second string
        num = 0;

        for (int k = j; k < s2.length() && k < j + 3; k++) {

            if (!Character.isDigit(s2.charAt(k))) {
                break;
            }

            num = num * 10 + (s2.charAt(k) - '0');

            if (solve(i, k + 1, diff - num)) {
                return true;
            }
        }

        // Match characters
        if (diff == 0 && i < s1.length() && j < s2.length()) {

            if (s1.charAt(i) == s2.charAt(j)) {

                if (solve(i + 1, j + 1, 0)) {
                    return true;
                }
            }
        }

        // Consume character from first string
        if (diff < 0 && i < s1.length()
                && Character.isLetter(s1.charAt(i))) {

            if (solve(i + 1, j, diff + 1)) {
                return true;
            }
        }

        // Consume character from second string
        if (diff > 0 && j < s2.length()
                && Character.isLetter(s2.charAt(j))) {

            if (solve(i, j + 1, diff - 1)) {
                return true;
            }
        }

        visited.add(key);

        return false;
    }
}