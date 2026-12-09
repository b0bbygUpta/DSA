// -- Leetcode 2301 -- 
// -- Match Substring After Replacment -- 

APPROACH I
  Using Hash Table Preprocessing + Brute Force 
  
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n=s.length(),
            m=sub.length();
        Map<Character,Set<Character>> map=new HashMap<>();
        for(char[] p: mappings){
            map.computeIfAbsent(p[0], c -> new HashSet<>()).add(p[1]);
        }
        for(int i=0;i<n-m+1;i++){
            for(int j=0;j<m;j++){
                if(
                    s.charAt(i+j) != sub.charAt(j) && 
                    (!map.containsKey(sub.charAt(j)) ||
                    !map.get(sub.charAt(j)).contains(s.charAt(i+j)))
                ){
                    break;
                }
                if(j == m-1){
                    return true;
                }
            }
        }
        return false;
    }
}

Complexity 
  Time 
    O(q+nm)
  Space 
    O(Mod(sigma) + min(q,Mod(sigma)^sq));
