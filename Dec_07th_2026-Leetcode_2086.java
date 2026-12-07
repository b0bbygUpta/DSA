// -- Leetcode 2086 -- 
// -- Minimum Number of Food Buckets to Feed the Hamsters -- 

APPROACH 
  Using Greedy 
  
class Solution {
    public int minimumBuckets(String hamsters) {
        int n=hamsters.length();
        int ans=0;
        for(int i=0;i<n;i++){
            if(hamsters.charAt(i) == 'H'){
                if(i+1<n && hamsters.charAt(i+1)=='.'){
                    ans++;
                    i+=2;
                }else if(i-1>=0 && hamsters.charAt(i-1)=='.'){
                        ans++;
                }else{
                    return -1;
                }
            }   
        }
        return ans;
    }
}

Complexity 
  Time 
    O(n) 
  Space 
    O(1)
