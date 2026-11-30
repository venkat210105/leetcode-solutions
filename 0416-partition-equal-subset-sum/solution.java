class Solution {
    int[][] dp;

    public boolean canPartition(int[] nums) {
        int s = 0;
        for (int i = 0; i < nums.length; i++)
            s += nums[i];

        if ((s & 1) == 1)
            return false;

        dp = new int[nums.length][s / 2 + 1];
        for (int i = 0; i < nums.length; i++)
            Arrays.fill(dp[i], -1);

        return check(0, 0, s / 2, nums);
    }

    boolean check(int i, int cs, int s, int[] a) {
        if (cs > s)
            return false;

        if (cs == s)
            return true;

        if (i == a.length)
            return false;

        if (dp[i][cs] != -1)
            return dp[i][cs] == 1;

        boolean pick = check(i + 1, cs + a[i], s, a);
        boolean notpick = check(i + 1, cs, s, a);

        dp[i][cs] = (pick || notpick) ? 1 : 0;
        return dp[i][cs] == 1;
    }
}