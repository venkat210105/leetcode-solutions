from typing import List

class Solution:
    def shiftDistance(self, s: str, t: str, nextCost: List[int], previousCost: List[int]) -> int:
        total_cost = 0
        
        for i in range(len(s)):
            s_char = s[i]
            t_char = t[i]
            
            if s_char == t_char:
                continue
            
            s_index = ord(s_char) - ord('a')
            t_index = ord(t_char) - ord('a')
            
            forward_cost = 0
            backward_cost = 0
            
            if s_index <= t_index:
                forward_distance = t_index - s_index
                backward_distance = s_index + 26 - t_index
            else:
                forward_distance = 26 - s_index + t_index
                backward_distance = s_index - t_index
            
            for j in range(forward_distance):
                forward_cost += nextCost[(s_index + j) % 26]
                
            for j in range(backward_distance):
                backward_cost += previousCost[(s_index - j) % 26]
            
            total_cost += min(forward_cost, backward_cost)
        
        return total_cost