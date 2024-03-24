class Solution(object):
    def reverse(self, x):
        """
        :type x: int
        :rtype: int
        """
        maxl=2**31-1
        minl=-2**31
        if(x>0):
            s=int(str(x)[::-1])
        else:
            x=-x
            s=-int(str(x)[::-1])
        if(minl<=s<=maxl):
            return s
        else:
            return 0