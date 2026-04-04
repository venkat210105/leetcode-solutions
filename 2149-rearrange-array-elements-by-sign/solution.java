class Solution {
    public int[] rearrangeArray(int[] nums) {
        ArrayList <Integer> p = new ArrayList<>();
        ArrayList <Integer> n = new ArrayList<>();
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]>0)
            p.add(nums[i]);
            else
            n.add(nums[i]);
        }
        int pi=0;
        int ni=0;
        for(int i=0;i<nums.length;i++)
        {
            if((i&1)==0)
            {
                nums[i]=p.get(pi);
                pi++;
            }
            else
            {nums[i]=n.get(ni);
            ni++;}
        }
        return nums;
    }
}