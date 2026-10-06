class Solution {
    public int uniquePaths(int m, int n) {
        int[][] dp = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                dp[i][j] = -1;
            }
        }
        return move(m-1, n-1, dp);
    }

    int move(int i, int j, int[][] dp) {
        if (i == 0 && j == 0 && dp[i][j] == -1) {
            dp[i][j] = 1;
            return 1;
        }
        if (i < 0 || j < 0)
            return 0;
        if (dp[i][j] != -1)
            return dp[i][j];

        int left = move(i - 1, j, dp);
        int up = move(i, j - 1, dp);
        dp[i][j]=left + up;
        return dp[i][j];
    }
}