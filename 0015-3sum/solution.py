class Solution:
    def threeSum(self, nums: List[int]) -> List[List[int]]:
        i=0
        nums.sort()
        s=set()
        
        while i<len(nums):
            j=i+1
            k=len(nums)-1
            while(j<k):
                ss=nums[i]+nums[j]+nums[k]
                if ss==0:
                    t=(nums[i],nums[j],nums[k])
                    j+=1
                    k-=1
                    s.add(tuple(sorted(t)))
                elif ss<0:
                    j+=1
                else:
                    k-=1
                
            i+=1
        return list(s)
