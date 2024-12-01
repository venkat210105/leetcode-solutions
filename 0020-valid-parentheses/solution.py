class Solution:
    def isValid(self, s: str) -> bool:
        if len(s) % 2 != 0:
            return False
        
        stack = []
        matching_brackets = {')': '(', '}': '{', ']': '['}
        
        for i in s:
            if i in matching_brackets.values():
                stack.append(i)
            elif i in matching_brackets:
                if not stack or stack[-1] != matching_brackets[i]:
                    return False
                stack.pop()
            else:
                return False
        
        return not stack
