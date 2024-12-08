class Solution:
    def generateParenthesis(self, n: int) -> List[str]:
        n=n*2
        result = []
        def create(ob,cb,s):
            if ob==n//2 and cb==n//2:
                result.append(s)
            if ob<n//2:
                create(ob+1,cb,s+'(')
            if cb<ob:
                create(ob,cb+1,s+')')
        create(0,0,'')
        return result