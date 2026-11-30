class Solution {
    public String removeStars(String s) {
        Deque<Character>s1=new ArrayDeque<Character>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='*')s1.pop();
            else s1.push(ch);
        }
        StringBuffer sb=new StringBuffer();
        while(!s1.isEmpty()) sb.append(s1.pop());
        return sb.reverse().toString();
    }
}