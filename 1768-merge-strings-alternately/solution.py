class Solution:
    def mergeAlternately(self, word1: str, word2: str) -> str:
        a=min(len(word1),len(word2))
        s=""
        for i in range(a):
            s=s+word1[i]
            s=s+word2[i]
        if(len(word1)>len(word2)):
            s=s+word1[i+1:]
        else:
            s=s+word2[i+1:]
        return s