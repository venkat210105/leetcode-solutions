class Solution:
    def findValidPair(self, s: str) -> str:
        from collections import Counter
        
        dc = Counter(s)

        for i in range(len(s) - 1):
            f_digit, s_digit = s[i], s[i + 1]

            if f_digit != s_digit and dc[f_digit] == int(f_digit) and dc[s_digit] == int(s_digit):
                return f_digit + s_digit

        return ""
