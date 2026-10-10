class Solution {
    int in = Integer.MAX_VALUE;
    public int coinChange(int[] coins, int amount) {
        int min=Integer.MAX_VALUE;
        int n=coins.length;
        int[][] dp = new int[n][amount+1];
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<amount+1;j++)
            dp[i][j]=-1;
        }
        int k=check(n-1,amount,coins,dp);
        if(k!=in)
        return k;
        return -1;
    }
    int check(int n,int a,int[] c,int[][] dp){
        if(n==0)
    {
        if(a-c[n]==0)
        return 1;
        if((a)%c[n]==0)
        return a/c[0];
        return in;
    }
    if (a == 0)
    return 0;
    if(dp[n][a]!=-1)
    return dp[n][a];
    int notpick=check(n-1,a,c,dp);
    int pick=in;
    if(a-c[n]>=0){
        int res = check(n, a - c[n], c,dp);
        if (res != in) {
            pick = 1 + res;
        }
        dp[n][a]=Math.min(pick,notpick);
        return dp[n][a];
    }
    dp[n][a]=Math.min(pick,notpick);
    return dp[n][a];
    }
}
