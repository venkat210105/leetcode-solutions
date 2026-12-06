class Solution {
    public int numDecodings(String s) {
        char[] arr = s.toCharArray();
        int[] dp=new int[arr.length];
        for(int i=0;i<arr.length;i++)
        {
            dp[i]=-1;
        }
        return fun(0,arr.length,arr,dp);
    }

    int fun(int i,int n,char[] c,int[] dp)
    {
        if(i>n)
        return 0;
        if(i==n)
        return 1;
        if(dp[i]!=-1)
        return dp[i];
        int a=0;
        int b=0;
        if(c[i]!='0')
        a=fun(i+1,n,c,dp);
        int num=0;
        if(i+1<n)
        num = (c[i] - '0') * 10 + (c[i+1] - '0');
        if(num>=10 && num<=26)
        b=fun(i+2,n,c,dp);
        dp[i]=a+b;
        return dp[i];
    }
}