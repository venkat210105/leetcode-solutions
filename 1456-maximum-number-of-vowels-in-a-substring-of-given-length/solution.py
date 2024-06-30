class Solution:
    def maxVowels(self, s: str, k: int) -> int:
        vowels = {'a', 'e', 'i', 'o', 'u'}
        max_v = 0
        cur_v = 0
        
        for i in range(k):
            if s[i] in vowels:
                cur_v += 1
        
        max_v = cur_v
        
        for i in range(k, len(s)):
            if s[i - k] in vowels:
                cur_v -= 1
            if s[i] in vowels:
                cur_v += 1
            
            max_v = max(max_v, cur_v)
        
        return max_v
