
class Solution {
    public int longestArithmetic(int[] nums) {

        int n = nums.length;

        // Step 1: Build difference array
        int[] diff = new int[n - 1];

        for (int i = 0; i < n - 1; i++) {
            diff[i] = nums[i + 1] - nums[i];
        }

        // Step 2: Build left array
        int[] left = new int[n - 1];
        left[0] = 1;

        for (int i = 1; i < n - 1; i++) {
            if (diff[i] == diff[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }
        }

        // Step 3: Build right array
        int[] right = new int[n - 1];
        right[n - 2] = 1;

        for (int i = n - 3; i >= 0; i--) {
            if (diff[i] == diff[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
        }

        // Step 4: Find longest original arithmetic subarray
        int longest = 1;

        for (int i = 0; i < n - 1; i++) {
            longest = Math.max(longest, left[i] + 1);
        }

        // We can extend an existing arithmetic subarray
        // by replacing one neighboring endpoint.
        int answer = Math.min(n, longest + 1);

        // Step 5: Try replacing every internal element
        for (int i = 1; i < n - 1; i++) {

            long sum = (long) nums[i - 1] + nums[i + 1];

            // The replacement must be an integer
            if (sum % 2 != 0) {
                continue;
            }

            long d = ((long) nums[i + 1] - nums[i - 1]) / 2;

            int leftCount = 0;
            int rightCount = 0;

            // Count equal differences on the left
            if (i >= 2 && diff[i - 2] == d) {
                leftCount = left[i - 2];
            }

            // Count equal differences on the right
            if (i + 1 < n - 1 && diff[i + 1] == d) {
                rightCount = right[i + 1];
            }

            int current = leftCount + rightCount + 3;

            answer = Math.max(answer, current);
        }

        return answer;
    }
}
