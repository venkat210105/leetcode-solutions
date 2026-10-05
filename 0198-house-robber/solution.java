import java.util.Arrays;
class Solution {
    public int rob(int[] nums) {
        int n=nums.length;
        int[] dp=new int[n+1];
        Arrays.fill(dp,-1);
       return check(n,0,nums,dp); 
    }
    int check(int n,int i,int[] nums,int[] dp)
    {
        if(i>=n)
        return 0;
        if(dp[i]!=-1)
        return dp[i];
        int pick=nums[i]+check(n,i+2,nums,dp);
        int notpick=check(n,i+1,nums,dp);
        dp[i]=Math.max(pick,notpick);
        return dp[i];
    }
}