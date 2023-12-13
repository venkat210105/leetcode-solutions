class Solution {
    public String reverseWords(String s) {
        String[] str= s.trim().split("\\s+");
        String out="";
        for(int i=0 ; i<str.length;i++)
        {
            out += str[str.length-i-1]+" ";
        }
        return out.trim();
    }
}