// -- Leetcode 2262 -- 
// -- Total Appeal of A String -- 

APPROACH I: 
  Using Contribution Method + Array 
  
class Solution {

    public long appealSum(String s) {
        int[] last = new int[26];
        Arrays.fill(last, -1);
        int n = s.length();
        long ans = 0;
        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            ans += (long) (i - last[c]) * (n - i);
            last[c] = i;
        }
        return ans;
    }
}

Complexity
  Time
    O(n)
  Space 
    O(26) // for array last[26]
