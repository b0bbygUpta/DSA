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
  Let 'n' be the length of nums
  Time 
    O(n)
  Space 
    O(1)

APPROACH II
  Using HashMap 
  
class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n=nums.length,
            m=operations.length;

        Map<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<n;i++){
            map.put(nums[i],i);
        }        
        
        for(int[] op: operations){
            int oldval=op[0],
                newval=op[1];
            int idx=map.get(oldval);
            nums[idx]=newval;
            
            map.remove(oldval);
            map.put(newval,idx);
        }
        return nums;
    }
}

Complexity
  Let 'n' be the length of nums
  Time 
    O(n)
  Space 
    O(n)

APPROACH III:
  Using HashMap

class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        List<Integer> list=new ArrayList<>();
        Map<Integer,Integer> map=new HashMap<>();
        for(int i: nums){
            map.put(i,map.getOrDefault(i,0)+1);
        }
        // for (int i : nums) {
        //     map.put(i, map.getOrDefault(i, 0) + 1);
        // }
        for(Map.Entry<Integer,Integer> e: map.entrySet()){
            if(e.getValue() == 2){
                list.add(e.getKey());
            }
        }
        return list;
    }
}

Complexity
  Time 
    O(n)
  Space 
    O(n)
