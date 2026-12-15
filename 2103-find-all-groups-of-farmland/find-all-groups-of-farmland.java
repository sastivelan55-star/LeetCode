
import java.util.*;

class Solution {
    public int[][] findFarmland(int[][] land) {

        int m = land.length;
        int n = land[0].length;

        List<int[]> result = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                // Check whether this is farmland
                if (land[i][j] == 1) {

                    // Check whether this is the top-left corner
                    boolean top = (i == 0 || land[i - 1][j] == 0);
                    boolean left = (j == 0 || land[i][j - 1] == 0);

                    if (top && left) {

                        // Find bottom-right row
                        int r2 = i;
                        while (r2 + 1 < m && land[r2 + 1][j] == 1) {
                            r2++;
                        }

                        // Find bottom-right column
                        int c2 = j;
                        while (c2 + 1 < n && land[i][c2 + 1] == 1) {
                            c2++;
                        }

                        // Store the rectangle coordinates
                        result.add(new int[]{i, j, r2, c2});
                    }
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}
