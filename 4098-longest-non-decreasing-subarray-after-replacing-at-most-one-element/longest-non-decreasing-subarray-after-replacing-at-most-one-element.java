
class Solution {
    public int longestSubarray(int[] nums) {

        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        // Step 1: Calculate left array
        left[0] = 1;

        for (int i = 1; i < n; i++) {

            if (nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }
        }

        // Step 2: Calculate right array
        right[n - 1] = 1;

        for (int i = n - 2; i >= 0; i--) {

            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
        }

        // Step 3: Find the answer without replacement
        int answer = 1;

        for (int i = 0; i < n; i++) {
            answer = Math.max(answer, left[i]);
        }

        // Step 4: Try replacing every index
        for (int i = 0; i < n; i++) {

            int leftLen = (i > 0) ? left[i - 1] : 0;
            int rightLen = (i < n - 1) ? right[i + 1] : 0;

            int current;

            // Can connect both sides
            if (i == 0 || i == n - 1 ||
                nums[i - 1] <= nums[i + 1]) {

                current = leftLen + 1 + rightLen;

            } else {

                // Can connect only one side
                current = Math.max(leftLen, rightLen) + 1;
            }

            answer = Math.max(answer, current);
        }

        return answer;
    }
}
