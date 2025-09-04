class Solution:
    def frequencySort(self, s: str) -> str:
        d=dict()
        for i in s:
            if i not in d:
                d[i]=1
            else:
                d[i]+=1
        sd = dict(sorted(d.items(), key=lambda x: (-x[1], x[0])))

        s=""
        for i in sd:
            s=s+i*sd[i]
        return s