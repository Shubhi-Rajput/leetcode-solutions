class Solution {
    public int calPoints(String[] operations) {
        Stack <Integer> stack = new Stack<>();
    //Deque<Integer> stack=new ArrayDeque<Integer>();//used as both stack and queue;double ended
    for(String o:operations){        
        if(o.equals("+")){
            int n=stack.size();
            stack.push(stack.get(n-1)+stack.get(n-2));
        }
        else if(o.equals("D")){
            stack.push(stack.peek() * 2);
        }
        else if(o.equals("C")){
            stack.pop();
        }
        else{
            stack.push(Integer.parseInt(o));
        }
    }
    int sum=0;
    while(!stack.isEmpty()){
        sum+=stack.pop();
    }
    return sum;
    }
}