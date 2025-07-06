class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int max,min=0;
        int c=0;
        int mc=0;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]!=0)
            c++;
            else{
                mc=Math.max(mc,c);
                c=0;
            }
        }
        mc=Math.max(mc,c);
        return mc;
    }
}