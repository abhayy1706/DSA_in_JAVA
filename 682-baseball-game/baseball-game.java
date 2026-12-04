class Solution {
    public int calPoints(String[] og) {
        Deque<Integer>stack=new ArrayDeque<>();
        for(String o:og){
            if(o.equals("+")){
                int total=stack.pop();
                int sum=total+stack.peek();;
                stack.push(total);
                stack.push(sum);
            }
            else if(o.equals("D")){
                stack.push(stack.peek()*2);
            }
            else if(o.equals("C")){
                stack.pop();
            }
            else {
                stack.push(Integer.parseInt(o));
            }
        }
        int total=0;
        for(int i:stack){
            total+=i;
        }
        return total;
    }
}