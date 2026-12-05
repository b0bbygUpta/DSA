// -- Leetcode 3561 -- 
// -- Resulting String After Adjacent Removals 

APPROACH I
  Using StringBuilder to store the result
  
class Solution {
    public String resultingString(String s) {
        StringBuilder sb=new StringBuilder();
        for(char c: s.toCharArray()){
            if(sb.length() > 0){
                int d=Math.abs(sb.charAt(sb.length()-1)-c);
                if(d == 1 || d == 25){
                    sb.deleteCharAt(sb.length()-1);
                    continue;
                }
            }
            sb.append(c);
        }
        return sb.toString();
    }
}

Complexity
  Time 
    O(n)
  Space 
    O(n)


APPROACH II
  Using Stack and StringBuilder 

class Solution {
    public String resultingString(String s) {
        int n=s.length();
        Stack<Character> st=new Stack<>();
        for(char c: s.toCharArray()){
            if(!st.isEmpty()){
                int d=Math.abs(st.peek()-c);
                if(d == 1 || d == 25){
                    // st.deleteCharAt(st.length()-1);
                    st.pop();
                    continue;
                }
            }
            st.push(c);
        }
        // return st.toString();
        // return help(st);

        return st.isEmpty()?"":help(st);
    }
    private String help(Stack<Character> st){
        StringBuilder sb=new StringBuilder();
        // sb.append(st.pop());
        for(char c: st){
            sb.append(c);
        }
        return sb.toString();
    }
}

