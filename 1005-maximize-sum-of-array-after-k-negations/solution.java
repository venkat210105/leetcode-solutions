class Solution {
    public int largestSumAfterKNegations(int[] nums, int k) {
        Arrays.sort(nums);
        int i=0;
        while(k>0 && i<nums.length && nums[i]<0)
        {
            nums[i]=-nums[i];
            i++;
            k--;
        }
        Arrays.sort(nums);
        if((k&1)==1)
        nums[0]=-nums[0];
        int s=0;
        for(int i1=0;i1<nums.length;i1++)
        s+=nums[i1];
        return s;
        
    }
}