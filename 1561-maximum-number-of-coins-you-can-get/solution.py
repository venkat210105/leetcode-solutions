class Solution(object):
    def maxCoins(self, piles):
        """
        :type piles: List[int]
        :rtype: int
        """
        piles.sort(reverse=True)
        i=len(piles)/3
        j=1
        s=0
        while(i>0):
            s=s+piles[j]
            j=j+2
            i-=1
        return s