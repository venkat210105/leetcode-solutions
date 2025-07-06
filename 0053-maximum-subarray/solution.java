class Solution {
    public int maxSubArray(int[] nums) {
        int i=1;
        int n=nums.length;
        int cur=nums[0];
        int mc=nums[0];
        while(i<n)
        {
            cur=Math.max(cur+nums[i],nums[i]);
            mc=Math.max(cur,mc);
            
            i++;
        }
        mc=Math.max(mc,cur);
        return mc;
    }
}