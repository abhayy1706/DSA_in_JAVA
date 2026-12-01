class Solution {
    public String removeDuplicates(String s) {
        Deque<Character> s1=new ArrayDeque<Character>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(s1.isEmpty()||s1.peek()!=s.charAt(i))s1.push(ch);
            else s1.pop();
        }
         StringBuffer sb=new StringBuffer();
        while(!s1.isEmpty()) sb.append(s1.pop());
        return sb.reverse().toString();
    }
}