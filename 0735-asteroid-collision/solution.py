class Solution:
    def asteroidCollision(self, asteroids: List[int]) -> List[int]:
        s = []

        for x in asteroids:
            f = False 

            while s and s[-1] > 0 and x < 0:
                if s[-1] < abs(x):
                    s.pop()
                elif s[-1] == abs(x):
                    s.pop()
                    f = True
                    break
                else:
                    f = True
                    break

            if not f:
                s.append(x)

        return s