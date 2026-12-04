class Solution {
    public String removeDuplicates(String s) {
        Deque<Character>stack=new ArrayDeque<>();
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(!stack.isEmpty() && stack.peek()==c)stack.pop();
            else stack.push(c);
        }
            StringBuffer sb=new StringBuffer();
            while(!stack.isEmpty())sb.append(stack.pop());
            return sb.reverse().toString();
    }
}