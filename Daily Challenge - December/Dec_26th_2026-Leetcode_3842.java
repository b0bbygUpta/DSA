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
