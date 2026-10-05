import java.util.Arrays;
class Solution {
    public boolean canJump(int[] nums) {
        int n=nums.length;
        int[] dp = new int[n+1];
        Arrays.fill(dp,-1);
        return check(n,0,nums,dp);
    }

    boolean check(int n,int i,int[] nums,int[] dp)
    {
        boolean f=false;
        if(i==n-1)
        return true;
        if(dp[i]!=-1)
        {
            if(dp[i]==0)
            return false;
            else
            return true;
        }
        for(int j=1;j<=nums[i];j++)
        {
            if(i+j<n && check(n,i+j,nums,dp))
            {
                f=true;
                dp[i]=1;
                return true;
            }
        }
        if(dp[i]!=1)
        dp[i]=0;
        return f;
    }
}