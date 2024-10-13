from typing import List
from itertools import product

class Solution:
    def letterCombinations(self, digits: str) -> List[str]:
        # If input is empty, return an empty list
        if not digits:
            return []
        
        # Mapping of digits to letters
        d = {
            '2': 'abc', '3': 'def', '4': 'ghi', '5': 'jkl', 
            '6': 'mno', '7': 'pqrs', '8': 'tuv', '9': 'wxyz'
        }
        groups = [d[digit] for digit in digits]
        
        return [''.join(combo) for combo in product(*groups)]
