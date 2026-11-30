class Solution {
    int dp[][];
    public int lengthOfLIS(int[] nums) {
        int n=nums.length;
        dp = new int[n][n + 1];
        for (int[] row : dp)
        Arrays.fill(row, -1);
        return check(0,n,-1,nums);
    }
    int check(int i,int n,int p,int[] a)
    {
        if(dp[i][p+1]!=-1)
        return dp[i][p+1];
        int pick=0;
        if(i==n-1)
        {
            if(p==-1 || a[i]>a[p])
            return 1;
            return 0;
        }


        if(p==-1 || a[i]>a[p])
        {
            pick=1+check(i+1,n,i,a);
        }
        
        int notpick=check(i+1,n,p,a);
    
        dp[i][p+1]=Math.max(pick,notpick);
        return dp[i][p+1];
    }
}