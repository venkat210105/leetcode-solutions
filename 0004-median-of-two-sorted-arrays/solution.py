class Solution(object):
    def findMedianSortedArrays(self, nums1, nums2):
        """
        :type nums1: List[int]
        :type nums2: List[int]
        :rtype: float
        """
        l=[]
        for i in nums1:
            l.append(i)
        for i in nums2:
            l.append(i)
        l.sort()
        c=len(l)/2
        if(len(l)%2==0):
            m=(l[c]+l[c-1])/2.0
            return m
        else:
            m=l[c]
            m=m/1.0
            return m
        