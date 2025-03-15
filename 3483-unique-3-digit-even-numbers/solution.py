from itertools import permutations
class Solution:
    def totalNumbers(self, digits: List[int]) -> int:
        e = z = o = 0
        for i in digits:
            if i & 1 == 0:
                e += 1
            if i == 0:
                z += 1
            if i & 1 == 1:
                o += 1
        
        num = set()
        for p in permutations(digits, 3):
            if p[0] != 0:
                number = p[0] * 100 + p[1] * 10 + p[2]
                if number % 2 == 0:
                    num.add(number)
        
        return len(num)
