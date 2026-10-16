class Solution {
    public int change(int amount, int[] coins) {
        int[][] dp = new int[coins.length][1+amount];
        for(int i=0;i<coins.length;i++)
        for(int j=0;j<1+amount;j++)
        dp[i][j]=-1;
        return check(amount,coins,0,0,dp);
    }
    int check(int a,int[] c,int i,int cur,int[][] dp)
    {
        if(cur>a)
        return 0;
        if(dp[i][cur]!=-1)
        return dp[i][cur];
        if(i==c.length-1)
        {
            if(cur==a)
            return 1;
            if(cur+c[i]<=a)
            {
                if((a-cur)%c[i]==0)
                return 1;
                return 0;
            }
            return 0;
            
        }
        int notpick=check(a,c,i+1,cur,dp);
        int pick=0;
        if(cur+c[i]<=a)
        {
            pick=check(a,c,i,cur+c[i],dp);
        }
        dp[i][cur]=notpick+pick;
        return dp[i][cur];
    }
}