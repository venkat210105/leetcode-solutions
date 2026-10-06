class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int min=Integer.MAX_VALUE;
        int[][] dp = new int[m][n];
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                dp[i][j]=Integer.MAX_VALUE;
            }
        }
        for(int i=0;i<n;i++)
        {
            min=Math.min(min,path(m, n, 0, i, matrix,dp));
        }
        return min;
    }

    int path(int m, int n, int i, int j, int[][] mm,int[][] dp) {
        int min = Integer.MAX_VALUE;
        if (i == m - 1) {
            return mm[i][j];
        }
        if(dp[i][j]!=Integer.MAX_VALUE)
        return dp[i][j];
        for (int jj = j - 1; jj <= j + 1; jj++) {
            if (jj >= 0 && jj < n){
                
                min = Math.min(min, mm[i][j] + path(m, n, i + 1, jj, mm,dp));
            }     
        }
        dp[i][j]=min;
        return min;
    }
}