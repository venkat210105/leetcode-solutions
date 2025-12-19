class Solution:
    def lengthOfLongestSubstring(self, s: str) -> int:
        ss = set()
        i = 0
        j = 0
        l = 0

        while j < len(s):
            if s[j] not in ss:
                ss.add(s[j])
                j += 1
                l = max(l, j - i)
            else:
                ss.remove(s[i])
                i += 1

        return l
