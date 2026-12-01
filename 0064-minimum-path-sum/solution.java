class Solution {
    int dp[][];

    public int minPathSum(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        dp = new int[rows][cols];
        for (int[] row : dp) Arrays.fill(row, -1);
        return check(0,0,0,grid,rows,cols);
    }
    int check(int i,int j,int cs,int[][] a,int r,int c)
    {
        if(dp[i][j]!=-1)
        return dp[i][j];
        if(i==r-1 && j==c-1)
        return a[i][j];
        int rt=Integer.MAX_VALUE;
        int ct=Integer.MAX_VALUE;
        if(i+1<r)
        rt=a[i][j]+check(i+1,j,cs,a,r,c);
        if(j+1<c)
        ct=a[i][j]+check(i,j+1,cs,a,r,c);
        dp[i][j]=Math.min(rt,ct);
        return dp[i][j];
    }
}