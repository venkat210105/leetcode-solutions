class Solution {
    public String reverseWords(String s) {
        //ArrayList<String> = new ArrayList<>();
        String[] parts = s.split(" ");
        StringBuilder sb = new StringBuilder();
        for(int i=parts.length-1;i>-1;i--)
        {
            if(!parts[i].equals(""))
            sb.append(parts[i]+" ");
        }
        return sb.toString().trim();
    }
}