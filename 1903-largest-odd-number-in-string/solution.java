class Solution {
    public String largestOddNumber(String num) {
        StringBuilder s = new StringBuilder();
        char c[] = num.toCharArray();
        for(int i=num.length()-1;i>-1;i--)
        {
            if ( (Integer.parseInt(String.valueOf(c[i])) & 1) == 1 )
                {
                    return num.substring(0, i + 1);
                }
            }
            return "";
        }
        
    }
