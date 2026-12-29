class Solution:
    def isPalindrome(self, s: str) -> bool:
        s = s.lower()
        a = ""
        for i in range(0, len(s)):
            if s[i].isalnum():
                a += s[i]
        return a == a[::-1]
        