class Solution:
    def trap(self, height: List[int]) -> int:
        s=0
        l=0
        r=len(height)-1
        lmax=0
        rmax=0
        while(l<r):
            lmax=max(lmax,height[l])
            rmax=max(rmax,height[r])
            if(height[l]<=height[r]):
                s+=lmax-height[l]
                l+=1
            elif(height[r]<height[l]):
                s+=rmax-height[r]
                r-=1
        return s
            