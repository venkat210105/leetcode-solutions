import java.util.*;
class Solution {
    public int[] plusOne(int[] digits) {
        if(digits.length==1 && digits[digits.length-1]==9)
        {
            int a[] = {1,0};
            return a;
        }
        for(int i=digits.length-1;i>=0;i--)
        {
            if(digits[i]<9)
            {
                digits[i]++;
                return digits;
            }
            digits[i]=0;
        }
        int sum = Arrays.stream(digits).sum();
        if(sum==0)
        {
            int n = digits.length;
            int a[] = new int[n+1];
            a[0]=1;
            for(int i=1;i<n+1;i++)
            {
                a[i]=0;
            }
            return a;
        }
        return digits;
    }
}