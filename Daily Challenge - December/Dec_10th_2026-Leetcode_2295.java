// -- Leetcode 2295 -- 
// -- Replace Elements in an Array -- 

APPROACH I
  Using Array
  
class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int[] idx=new int[1000001];
        for(int i=0;i<nums.length;i++){
            idx[nums[i]]=i;
        }
        for(int[] op: operations){
            nums[idx[op[0]]]=op[1];
            idx[op[1]]=idx[op[0]];
        }
        return nums;
    }
}

Complexity
  Time 
    O(n)
  Space 
    O(1)
