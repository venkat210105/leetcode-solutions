class Solution:
    def combinationSum2(self, c: List[int], t: int) -> List[List[int]]:
        k=[]
        c.sort()
        def h(c,t,l,idx):
            if t==0:
                k.append(l[:])
            for i in range(idx, len(c)):
                if i > idx and c[i] == c[i - 1]:  
                    continue
                if c[i] > t:  
                    break
            
                l.append(c[i])
                h(c,t-c[i],l,i+1)
                l.pop()
                
        h(c,t,[],0)
        return k
