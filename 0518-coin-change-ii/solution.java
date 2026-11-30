class Solution {
    int[][] dp; 
    public int change(int amount, int[] coins) {
        dp= new int[coins.length][amount+1];
        for(int i=0;i<coins.length;i++)
        for(int j=0;j<=amount;j++)
        dp[i][j]=-1;
        return check(0,0,amount,coins);
    }
    int check(int i,int cs,int s,int[] a)
    {
        if(cs<s && dp[i][cs]!=-1)
        return dp[i][cs];
        if(cs==s)
        return 1;
        if(i==a.length-1)
        {
            if((s-cs)%a[i]==0)
            return 1;
            return 0;
        }
        if(cs>s)
        return 0;
        int pick=check(i,cs+a[i],s,a);
        int notpick=check(i+1,cs,s,a);
        dp[i][cs]=pick+notpick;
        return dp[i][cs];
    }
}