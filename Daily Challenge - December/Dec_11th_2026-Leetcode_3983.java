// -- Leetcode 3983 -- 
// -- Subsequence After One Replacement --

APPROACH I 
  Using Dynamic Programming + Traversing the Source String

class Solution {

    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(),
            m = t.length();
        if (n > m) {
            return false;
        }

        int a = -1;
        int b = -1;

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            while (b + 1 < m && t.charAt(b + 1) != ch) {
                b++;
            }
            b = Math.min(a + 1, b + 1);

            while (a + 1 < m && t.charAt(a + 1) != ch) {
                a++;
            }
            a++;

            if (b >= m) {
                return false;
            }
        }

        return true;
    }
}


Complexity
  Time 
    O(n+m)
  Space 
    O(1)


APPOACH II 
  Using Dynamic Programming + Traversing the Target String

class Solution {

    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(),
            m = t.length();
        if (n > m) {
            return false;
        }

        int a = 0;
        int b = 0;

        for (int i = 0; i < m; i++) {
            char ch = t.charAt(i);
            b = Math.max(a + 1, b < n && ch == s.charAt(b) ? b + 1 : b);

            if (a < n && ch == s.charAt(a)) {
                a++;
            }
        }

        return b >= n;
    }
}
