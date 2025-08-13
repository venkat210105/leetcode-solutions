class Solution {
    public boolean rotateString(String s, String goal) {
        StringBuilder sb = new StringBuilder(s);
        int k=s.length();
        int l=s.length();
        if (sb.toString().equals(goal))
        return true;
        while(k>0)
        {
            k--;
            StringBuilder sbb = new StringBuilder();
            sbb.append(sb.charAt(l - 1));
            sbb.append(sb.substring(0, l - 1));
            if (sbb.toString().equals(goal))
            {
                return true;
            }
            sb=sbb;
        }
        return false;

    }
}