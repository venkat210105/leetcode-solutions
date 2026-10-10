class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int n=nums.length;
        int s=0;
        for(int i=0;i<n;i++)
        s+=nums[i];
        int[][] dp = new int[n][2*s+1];
        for(int i=0;i<n;i++)
        for(int j=0;j<2*s+1;j++)
        dp[i][j]=-1;
        
        return check(n-1,target,nums,dp,s);
    }
    int check(int i,int t,int[] a,int[][] dp,int s)
    {
        if (t < -s || t > s)
    return 0;
        if(i==0)
        {
            if(t+a[i]==0 && t-a[i]==0)
            return 2;
            if(t+a[i]==0 || t-a[i]==0)
            return 1;
            return 0;
        }
        if(dp[i][t+s]!=-1)
        return dp[i][t+s];
        int add=check(i-1,t+a[i],a,dp,s);
        int sub=check(i-1,t-a[i],a,dp,s);
        dp[i][t+s]=add+sub;
        return dp[i][t+s];
    }
}