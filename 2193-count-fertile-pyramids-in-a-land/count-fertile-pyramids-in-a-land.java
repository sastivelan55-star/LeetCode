
class Solution {

    public int countPyramids(int[][] grid) {
        return count(grid, true) + count(grid, false);
    }

    private int count(int[][] grid, boolean downward) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m][n];
        int count = 0;

        int start = downward ? m - 1 : 0;
        int end = downward ? -1 : m;
        int step = downward ? -1 : 1;

        for (int i = start; i != end; i += step) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 0) {
                    continue;
                }

                dp[i][j] = 1;

                if (j > 0 && j < n - 1) {

                    // IMPORTANT: Correct next row
                    int nextRow = downward ? i + 1 : i - 1;

                    if (nextRow >= 0 && nextRow < m) {
                        dp[i][j] += Math.min(
                            dp[nextRow][j - 1],
                            Math.min(
                                dp[nextRow][j],
                                dp[nextRow][j + 1]
                            )
                        );
                    }
                }

                count += dp[i][j] - 1;
            }
        }

        return count;
    }
}
