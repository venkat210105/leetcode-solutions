class Solution:
    def nextGreaterElement(self, nums1: List[int], nums2: List[int]) -> List[int]:
        s=[nums2[-1]]
        d={nums2[-1]:-1}
        for i in range(len(nums2)-2,-1,-1):
            if(s[-1]>nums2[i]):
                d[nums2[i]]=s[-1]
                s.append(nums2[i])
            else:
                while(len(s)!=0 and nums2[i]>s[-1]):
                    s.pop()
                if(len(s)==0):
                    d[nums2[i]]=-1
                else:
                    d[nums2[i]] = s[-1]
                s.append(nums2[i])
                
        k=[]
        for i in nums1:
            k.append(d[i])
        return k