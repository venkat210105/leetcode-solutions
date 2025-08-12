class Solution {
    public String removeOuterParentheses(String s) {
        StringBuilder result = new StringBuilder();
        int d = 0;

        for (char ch : s.toCharArray()) {
            if (ch == '(') {
                if (d > 0) result.append(ch); 
                d++;
            } else {
                d--;
                if (d > 0) result.append(ch); 
            }
        }

        return result.toString();
    }
}
