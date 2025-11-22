class Solution {
    public int largestPerimeter(int[] nums) {
        Arrays.sort(nums);
        int n=nums.length;
        int a=0;
        int b=1;
        int c=2;
        int p=0;
        for(c=2;c<n;c++)
        {
            if(nums[a]+nums[b]>nums[c])
            {
                p=nums[a]+nums[b]+nums[c];
                
            }
            a=b;
            b=c;
        }
        return p;
    }
}