import java.util.*;

class Solution {
    public int minDeletion(String s, int k) {

        int[] freq = new int[26];

        // Count frequency of each character.
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        // Count distinct characters.
        int distinct = 0;

        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                distinct++;
            }
        }

        // Already have at most k distinct characters.
        if (distinct <= k) {
            return 0;
        }

        // Sort frequencies in ascending order.
        Arrays.sort(freq);

        int deletions = 0;
        int remove = distinct - k;

        // Delete the least frequent characters completely.
        for (int i = 0; i < 26 && remove > 0; i++) {
            if (freq[i] > 0) {
                deletions += freq[i];
                remove--;
            }
        }

        return deletions;
    }
}