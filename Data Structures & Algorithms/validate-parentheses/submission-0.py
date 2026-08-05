class Solution:
    def isValid(self, s: str) -> bool:
        stk = []

        for ch in s:

            if ch in "({[":
                stk.append(ch)

            elif ch == ")":
                if not stk or stk[-1] != "(":
                    return False
                stk.pop()

            elif ch == "}":
                if not stk or stk[-1] != "{":
                    return False
                stk.pop()

            elif ch == "]":
                if not stk or stk[-1] != "[":
                    return False
                stk.pop()

        return len(stk) == 0