class Solution {
    public int[] rearrangeArray(int[] nums) {
        int[] res = new int[nums.length];
        int pi = 0, ni = 1;

        for (int x : nums) {
            if (x > 0) {
                res[pi] = x;
                pi += 2;
            } else {
                res[ni] = x;
                ni += 2;
            }
        }
        return res;
    }
}