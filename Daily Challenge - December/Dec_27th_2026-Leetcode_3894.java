// -- Leetcode 3894 -- 
// -- Traffic Signal Color -- 

APPROACH I: 
  Using Nested if-else loop
  
class Solution {
    public String trafficSignal(int timer) {
        
        if(timer == 0) return "Green";
        else if(timer == 30) return "Orange";
        else if(timer>30 && timer<=90) return "Red";
        else return "Invalid";
    }
}

Complexity:
  Time 
    O(1)
  Space 
    O(1)
