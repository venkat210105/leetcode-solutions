class Solution {
    public boolean canJump(int[] nums) {
        int n = nums.length;
        boolean b[] = new boolean[n];
        int idx;
        if (nums.length == 1 && nums[0] != 0)
            return true;
        b[0]=true;
        for (int i = 0; i < n; i++) {

            if (b[i] == true) {
                int k = 1;
                while (i + k < nums.length && k <= nums[i]) {

                    b[i + k] = true;
                    k++;
                }
            }
        }
        return b[n - 1];
    }
}