class Solution(object):
    def lengthOfLastWord(self, s):
        """
        :type s: str
        :rtype: int
        """
        l=[]
        for i in s.split():
            l.append(i)
        return len(l[-1])