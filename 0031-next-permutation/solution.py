class Solution:
    def nextPermutation(self, nums: List[int]) -> None:
        n = len(nums)
        
        # Step 1: Find the first decreasing element from the end
        for i in range(n-2, -1, -1):
            if nums[i] < nums[i+1]:
                # Step 2: Find the smallest number greater than nums[i] from the end
                for j in range(n-1, i, -1):
                    if nums[j] > nums[i]:
                        nums[i], nums[j] = nums[j], nums[i]
                        break
                # Step 3: Sort the tail after index i
                nums[i+1:] = sorted(nums[i+1:])
                return
        
        # If no pivot found, the array is in descending order -> reverse it
        nums.reverse()
