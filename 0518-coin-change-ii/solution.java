class Solution {
    public int change(int amount, int[] coins) {
        int n=coins.length;
        
        int s=0;
        
        for(int i=0;i<n;i++)
        {
            
            s+=coins[i];
        }
        int[][] dp = new int[n][amount+1];
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<=amount;j++)
            {
                dp[i][j]=-1;
            }
        }
        return fun(0,0,amount,s,coins,n,dp);
    }

    int fun(int i,int c,int t,int s,int[] a,int n,int[][] dp)
    {
        if(i==n-1)
        {
            if((t-c)%a[i]==0)
            return 1;
            return 0;
        }
        if(dp[i][c]!=-1)
        return dp[i][c];
        if(c==t)
        return 1;
        int pick=0;
        if(c+a[i]<=t)
        pick=fun(i,c+a[i],t,s,a,n,dp);
        int notpick=fun(i+1,c,t,s,a,n,dp);
        dp[i][c]=pick+notpick;
        return dp[i][c];
    }
}