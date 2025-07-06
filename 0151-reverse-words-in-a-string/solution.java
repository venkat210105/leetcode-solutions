class Solution {
    public String reverseWords(String s) {
        String[] resplit=s.split("\\s+");
        int i=0;
        int j=resplit.length-1;

        while(i<j)
        {
            String t=resplit[i];
            resplit[i]=resplit[j];
            resplit[j]=t;
            i++;
            j--;
        }
        s=String.join(" ",resplit);
        s=s.strip();
        return s;
    }
}