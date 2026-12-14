class Solution {
    public int countPyramids(int[][] grid) {
        return count(grid, true) + count(grid, false);
    }

    private int count(int[][] grid, boolean upright) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] dp = new int[m][n];
        int total = 0;

        if (upright) {
            for (int r = m - 1; r >= 0; r--) {
                for (int c = 0; c < n; c++) {
                    if (grid[r][c] == 1) {
                        if (r + 1 < m && c - 1 >= 0 && c + 1 < n) {
                            dp[r][c] = 1 + Math.min(
                                dp[r + 1][c],
                                Math.min(dp[r + 1][c - 1], dp[r + 1][c + 1])
                            );
                        } else {
                            dp[r][c] = 1;
                        }
                        if (dp[r][c] > 1) {
                            total += dp[r][c] - 1;
                        }
                    }
                }
            }
        } else {
            for (int r = 0; r < m; r++) {
                for (int c = 0; c < n; c++) {
                    if (grid[r][c] == 1) {
                        if (r - 1 >= 0 && c - 1 >= 0 && c + 1 < n) {
                            dp[r][c] = 1 + Math.min(
                                dp[r - 1][c],
                                Math.min(dp[r - 1][c - 1], dp[r - 1][c + 1])
                            );
                        } else {
                            dp[r][c] = 1;
                        }
                        if (dp[r][c] > 1) {
                            total += dp[r][c] - 1;
                        }
                    }
                }
            }
        }

        return total;
    }
}