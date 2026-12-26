// -- Leetcode 3842 -- 
// -- Toggle Light Bulbs -- 

APPROACH I: 
  Using HashSet + .steram()
  
class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> set=new HashSet<>();
        for(int i=0;i<bulbs.size();i++){
            if(!set.contains(bulbs.get(i))){
                set.add(bulbs.get(i));
            }
            else{
                set.remove(bulbs.get(i));
            }
        }
        // return set.toList();
        return set.stream().sorted(Comparator.naturalOrder()).collect(Collectors.toList());
        // List<String> list = set.stream().collect(Collectors.toList());


    }
}

Complexity
  Let k=size of HashSet and n=size of bulbs
  Time 
    O(n+klogk) or O(nlogn)
  Space 
    O(k)

APPROACH II: 
  Using boolean[] array
    
class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] test=new boolean[101];
        for(int i=0;i<bulbs.size();i++){
            test[bulbs.get(i)]=!test[bulbs.get(i)];
        }
        
        List<Integer> ans=new ArrayList<>();
        
        for(int i=0;i<101;i++){
            if(test[i]){
                ans.add(i);                 
            }
        }        
        return ans;
    }
}

Complexity
  Time 
    O(n+101) = O(n) 
  Space 
    O(101) = O(1)
