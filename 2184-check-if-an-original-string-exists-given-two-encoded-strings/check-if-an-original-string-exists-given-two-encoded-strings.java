import java.util.*;

class Solution {

    public boolean possiblyEquals(String s1, String s2) {

        HashMap<String, Boolean> memo = new HashMap<>();

        return dfs(s1, s2, 0, 0, 0, memo);
    }

    private boolean dfs(
        String s1,
        String s2,
        int i,
        int j,
        int diff,
        HashMap<String, Boolean> memo
    ) {

        // Both strings are completely processed.
        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        // Create a unique key for the current state.
        String key = i + "," + j + "," + diff;

        if (memo.containsKey(key)) {
            return memo.get(key);
        }

        boolean result = false;

        // Case 1: Process digits in s1.
        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {

            int num = 0;

            for (int k = i; k < s1.length()
                    && k < i + 3
                    && Character.isDigit(s1.charAt(k)); k++) {

                num = num * 10 + (s1.charAt(k) - '0');

                if (dfs(s1, s2, k + 1, j, diff + num, memo)) {
                    result = true;
                    break;
                }
            }
        }

        // Case 2: Process digits in s2.
        if (!result && j < s2.length()
                && Character.isDigit(s2.charAt(j))) {

            int num = 0;

            for (int k = j; k < s2.length()
                    && k < j + 3
                    && Character.isDigit(s2.charAt(k)); k++) {

                num = num * 10 + (s2.charAt(k) - '0');

                if (dfs(s1, s2, i, k + 1, diff - num, memo)) {
                    result = true;
                    break;
                }
            }
        }

        // Case 3: s1 has extra wildcard characters.
        if (!result && diff > 0 && j < s2.length()
                && Character.isLetter(s2.charAt(j))) {

            result = dfs(s1, s2, i, j + 1, diff - 1, memo);
        }

        // Case 4: s2 has extra wildcard characters.
        if (!result && diff < 0 && i < s1.length()
                && Character.isLetter(s1.charAt(i))) {

            result = dfs(s1, s2, i + 1, j, diff + 1, memo);
        }

        // Case 5: Both current characters are letters.
        if (!result && diff == 0
                && i < s1.length()
                && j < s2.length()
                && Character.isLetter(s1.charAt(i))
                && Character.isLetter(s2.charAt(j))
                && s1.charAt(i) == s2.charAt(j)) {

            result = dfs(s1, s2, i + 1, j + 1, diff, memo);
        }

        // Save the result.
        memo.put(key, result);

        return result;
    }
}