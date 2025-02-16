class Solution:
    def hasSpecialSubstring(self, s: str, k: int) -> bool:
        c=1
        if len(s)==1 and k==1:
                return True
        for i in range(1,len(s)):
            
            if s[i]==s[i-1]:
                c+=1
            else:
                if c==k:
                    print('true')
                    return True
                c=1
        if c==k:
            return True
        print('false')
        return False