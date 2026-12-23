import java.util.*;

class Solution {
    public long appealSum(String s) {

        int n = s.length();

        int[] last = new int[26];
        Arrays.fill(last, -1);

        long currentAppeal = 0;
        long totalAppeal = 0;

        for (int i = 0; i < n; i++) {

            char ch = s.charAt(i);

            int index = ch - 'a';

            currentAppeal += i - last[index];

            totalAppeal += currentAppeal;

            last[index] = i;
        }

        return totalAppeal;
    }
}