// -- Leetcode 2256 -- 
// Minimum Average Difference -- 

APPROACH 
  Using Prefix Sum 
  
class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n=nums.length;
        long sum=0;
        int ans=0;

        for(int i: nums){
            sum+=i;
        }
        
        long sum2=0;
        long pre=Long.MAX_VALUE;

        for(int i=0;i<n;i++){
            sum2+=nums[i];
            sum-=nums[i];            
            long first=sum2/(i+1);          
            long second=(i == n-1)?0:sum/(n-i-1);            
            // System.out.println("first: "+first+"second: "+second);

            long diff=Math.abs(first-second);
            // System.out.println("diff: "+diff);
            // int pre=diff+1;
            
            if(pre>diff){
                ans=i;
                pre=diff;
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
