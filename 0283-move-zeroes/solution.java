class Solution {
    public void moveZeroes(int[] nums) {
        List <Integer> a = new ArrayList<>();
        for(int i:nums)
        {
            if(i!=0)
            {
                a.add(i);
            }
        }
        int dif = nums.length-a.size();
        for(int i=0;i<dif;i++)
        {
            a.add(0);
        }
        for (int i = 0; i < nums.length; i++) {
            nums[i] = a.get(i);
        }
    }
}