class Solution {
    public int[] decompressRLElist(int[] nums) {
        int n=nums.length;
        int d[] = new int[n/2];
        int k=0;
        for(int i=0;i<n;i+=2)
        {
            
            d[k]=nums[i];
            k++;
        }
        for(int i=0;i<n/2;i++)
        {
            System.out.print(d[i]+" ");
        }

        int sum = 0;
        for (int num : d) {
            sum += num;
        }

        k=0;
        int a[] = new int[sum];
        for(int i=0;i<d.length;i++)
        {
            while(d[i]>0)
            {
                a[k]=nums[2*i+1];
                k++;
                d[i]-=1;
            }
        }
        return a;
    }
}