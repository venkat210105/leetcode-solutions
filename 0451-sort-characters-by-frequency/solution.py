class Solution:
    def frequencySort(self, s: str) -> str:
        d=Counter(s)
        sd = dict(sorted(d.items(), key=lambda x: (-x[1], x[0])))

        s=""
        for i in sd:
            s=s+i*sd[i]
        return s