class Solution {
    public List<Integer> majorityElement(int[] nums) {
        ArrayList<Integer> a = new ArrayList<>();
        if (nums.length == 1) {
            a.add(nums[0]);
            return a;
        }
        int can1 = nums[0];
        int can2 = nums[1];
        int c1 = 0;
        int c2 = 0;
        int i = 0;
        while (i < nums.length) {
            if (nums[i] == can1)
                c1++;
            else if (nums[i] == can2)
                c2++;
            else if (c1 == 0) {
                can1 = nums[i];
                c1++;
            } else if (c2 == 0) {
                can2 = nums[i];
                c2++;
            } else if (nums[i] != can1 && nums[i] != can2) {
                c1--;
                c2--;
            }

            i++;
        }

        c1 = 0;
        c2 = 0;
        for (int x : nums) {
            if (x == can1)
                c1++;
            else if (x == can2)
                c2++;
        }

        if (c1 > nums.length / 3)
            a.add(can1);
        if (c2 > nums.length / 3)
            a.add(can2);
        return a;
    }
}