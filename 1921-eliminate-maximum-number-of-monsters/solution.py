class Solution:
    def eliminateMaximum(self, dist: List[int], speed: List[int]) -> int:
        t=[]
        c=1
        for i in range(len(dist)):
            t.append(dist[i]/speed[i])
        t.sort()
        for i in range(len(t)):
            if(i>=t[i]):
                i-=1
                break
        return i+1