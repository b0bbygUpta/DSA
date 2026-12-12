// -- Leetcode 3732 -- 
// -- Maximum Product fo Three Elements After One Replacement -- 

APPROACH I 
  Using Sorting by Absolute Value
  
class Solution {
    public long maxProduct(int[] nums) {
        Integer[] arr=new Integer[nums.length];
        for(int i=0;i<nums.length;i++){
            arr[i]=nums[i];
        }
        Arrays.sort(arr, (a,b) -> Math.abs(b)-Math.abs(a));       
        return 100000L*Math.abs((long)arr[0])*Math.abs((long)arr[1]);
    }
}

Complexity
  Time 
    O(nlogn)
  Space 
    O(n)

APPROACH II 
  Using Greedy 

class Solution {
  public long maxProduct(int[] nums) {
    long max1=0;  // max1 = maximum 
    long max2=0;   // max2 = second maximum 
    for(int i: nums){
      long v=Math.abs((long)i);
      if(v>max1){
        max2=max1;
        max1=v;
      }else if(v>max2){
        max2=v;
      }
    }
    return max1*max2*100000L;
  }
}
    
Complexity
  Time 
    O(n)
  Space 
    O(1)
