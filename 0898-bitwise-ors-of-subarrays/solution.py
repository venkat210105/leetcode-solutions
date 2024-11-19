class Solution:
    def subarrayBitwiseORs(self, arr: List[int]) -> int:
        s=set()
        cur=set()
        for i in arr:
            cur ={i|x for x in cur}|{i}
            s.update(cur)
        return (len(s))