class Solution:
    def nextGreaterElements(self, nums: List[int]) -> List[int]:
        s=[nums[-1]]
        l=[]
        n = len(nums)
        for idx in range(2*n-1,-1,-1):
            i=idx%n
            if(s[-1]>nums[i]):
                if(idx<n):
                    l.append(s[-1])
                s.append(nums[i])
            else:
                while(len(s)!=0 and nums[i]>=s[-1]):
                    s.pop()
                if(len(s)==0):
                    if(idx<n):
                        l.append(-1)
                else:
                    if(idx<n):
                        l.append(s[-1])
                s.append(nums[i])
        return l[::-1]