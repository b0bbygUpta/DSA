// -- Leetcode 319 -- 
// -- Bulb Switcher -- 

class Solution {
    public int bulbSwitch(int n) {
        int ans=0;
        // for(int i=1;i*i<=n;i++){
        //     if(i*i<=n){
        //         ans++;
        //     }
        // }
        int i=1;
        while(i*i<=n){
            ans++;
            i++;
        }
        return ans;
    }
}

Complexity
    Time 
        O(n)
    Space 
        O(1)
