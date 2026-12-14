
class Solution {

    private int count(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m][n];

        // Copy grid into DP
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                dp[i][j] = grid[i][j];
            }
        }

        int count = 0;

        // Bottom to top
        for (int i = m - 2; i >= 0; i--) {

            for (int j = 1; j < n - 1; j++) {

                if (dp[i][j] == 1) {

                    dp[i][j] = 1 + Math.min(
                        dp[i + 1][j - 1],
                        Math.min(
                            dp[i + 1][j],
                            dp[i + 1][j + 1]
                        )
                    );

                    count += dp[i][j] - 1;
                }
            }
        }

        return count;
    }

    public int countPyramids(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        // Normal pyramids
        int ans = count(grid);

        // Reverse the grid vertically
        int[][] reversed = new int[m][n];

        for (int i = 0; i < m; i++) {
            reversed[i] = grid[m - 1 - i].clone();
        }

        // Inverted pyramids
        ans += count(reversed);

        return ans;
    }
}
