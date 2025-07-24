class Solution:
    def lengthOfLongestSubstring(self, s: str) -> int:
        l = 0
        r = 0
        ll = 0  
        ml = 0  
        d = dict()

        while r < len(s):
            if s[r] in d and d[s[r]] >= l:
                l = d[s[r]] + 1
            d[s[r]] = r
            ll = r - l + 1
            ml = max(ml, ll)
            r += 1

        return ml
