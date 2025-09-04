class Solution {
    public int[] xorQueries(int[] arr, int[][] q) {
        int a[] = new int[q.length];
        for(int i=0;i<q.length;i++)
        {
            int s=0;
            int ii=q[i][0];
            int jj=q[i][1];
            while(ii<=jj)
            {
                s=s^arr[ii];
                ii++;
            }
            a[i]=s;
        }
        return a;
    }
}