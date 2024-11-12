class Solution:
    def numJewelsInStones(self, jewels: str, stones: str) -> int:
        # Convert jewels to a set for O(1) lookup times
        jewel_set = set(jewels)
        count = 0

        # Count each stone that is also a jewel
        for stone in stones:
            if stone in jewel_set:
                count += 1

        return count
