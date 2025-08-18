class Solution {
    public int maxProfit(int[] a) {
        int mini=a[0];
        int p=0;
        for(int i=1;i<a.length;i++)
        {
            p=Math.max(p,a[i]-mini);
            mini=Math.min(mini,a[i]);
        }
        return p;
    }
}