class Solution:
    def minExtraChar(self, s: str, dictionary: List[str]) -> int:
        dp = [-1] * (len(s) + 1)
        def check(i):
            if(i==len(s)):
                return 0
            if(dp[i]!=-1):
                return dp[i]
            pick = float('inf')
            notpick=1+check(i+1)
            for word in dictionary:
                if(s.startswith(word, i)):
                    pick=min(pick,check(i+len(word)))
                
            dp[i]=min(pick,notpick)
            return dp[i]
        return check(0)

            
        