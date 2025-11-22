class Solution {
    public boolean canThreePartsEqualSum(int[] arr) {
        int s = 0;
        for (int i = 0; i < arr.length; i++)
            s += arr[i];

        if (s % 3 != 0)
            return false;

        int t = s / 3;
        int c = 0;
        int cur = 0;

        for (int i = 0; i < arr.length; i++) {
            cur += arr[i];

            if (cur == t) {
                c++;
                cur = 0;

                // Found 2 parts and still have space for 3rd
                if (c == 2 && i < arr.length - 1) {
                    return true;
                }
            }
        }
        return false;
    }
}
