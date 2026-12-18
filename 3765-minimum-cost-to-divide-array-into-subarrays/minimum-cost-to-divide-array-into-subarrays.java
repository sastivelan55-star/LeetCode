
class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;

        // Step 1: Build prefix sum arrays
        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        // Step 2: Initialize DP
        long[] dp = new long[n + 1];

        for (int i = 1; i <= n; i++) {
            dp[i] = Long.MAX_VALUE;
        }

        dp[0] = 0;

        // Step 3: Try every possible last subarray
        for (int i = 1; i <= n; i++) {

            for (int l = 0; l < i; l++) {

                // Cost sum of the last subarray
                long segmentCost =
                    prefixCost[i] - prefixCost[l];

                // First part of the cost
                long current =
                    prefixNums[i] * segmentCost;

                // Additional cost for creating a new subarray
                if (l > 0) {
                    current += (long) k *
                        (prefixCost[n] - prefixCost[l]);
                }

                // Update minimum cost
                dp[i] = Math.min(
                    dp[i],
                    dp[l] + current
                );
            }
        }

        // Step 4: Add the common constant
        return dp[n] + (long) k * prefixCost[n];
    }
}
