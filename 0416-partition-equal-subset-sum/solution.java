class Solution {
    public boolean canPartition(int[] nums) {
        int sum = 0;
        for (int x : nums) {
            sum += x;
        }
        if ((sum & 1) == 0)
        sum=sum/2;
        else    
        return false;           
        int n=nums.length;
        Boolean[][] dp = new Boolean[n][sum+1];
        return check(n-1,sum,nums,dp);
    }

    boolean check(int i,int t,int[] nums,Boolean[][] dp)
    {
        if(t==0)
        return true;
        if(i==0) return nums[i]==t;
        if(dp[i][t]!=null)
        return dp[i][t];
        boolean notpick=check(i-1,t,nums,dp);
        boolean pick=false;
        if(nums[i]<=t) pick=check(i-1,t-nums[i],nums,dp);
        dp[i][t]=pick||notpick;
        return dp[i][t];
    }
}