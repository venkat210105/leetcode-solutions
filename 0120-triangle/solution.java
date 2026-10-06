class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int m=triangle.size();
        int n=triangle.get(m-1).size();
        int[][] dp=new int[m][n];
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                dp[i][j]=Integer.MAX_VALUE;
            }
        }
        return path(m,n,0,0,triangle,dp);
    }
    int path(int m,int n,int i,int j,List<List<Integer>> t,int[][] dp)
    {
        int min=Integer.MAX_VALUE;
        if(i==m-1)
        {
            return t.get(i).get(j);
        }
        if(dp[i][j]!=Integer.MAX_VALUE)
        return dp[i][j];
        min=Math.min(t.get(i).get(j)+path(m,n,i+1,j,t,dp),t.get(i).get(j)+path(m,n,i+1,j+1,t,dp));
        dp[i][j]=min;
        return min;
    }
}