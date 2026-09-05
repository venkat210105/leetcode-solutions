class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int len=cardPoints.length-k;
        int s=0;
        int ms=0;
        int l=0;
        int r=len-1;
        int lf=0;
        int rf=0;
        ms=Integer.MAX_VALUE;
        int as=0;
        for(int i=0;i<len;i++)
        {
            s+=cardPoints[i];
        }
        ms=Math.min(s,ms);
        while(r<cardPoints.length-1)
        {
            s=s-cardPoints[l]+cardPoints[r+1];
            l++;
            r++;
            ms=Math.min(s,ms);
        }
        for(int i=0;i<cardPoints.length;i++)
        as+=cardPoints[i];
        return as-ms;
    }
}