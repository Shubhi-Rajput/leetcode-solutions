class Solution {
    public String removeStars(String s) {
        StringBuilder result= new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i) == '*'){
                result.deleteCharAt(result.length()-1);
            } else{
                result.append(s.charAt(i));
            }
        }
        return result.toString();
    }
}
/*        Stack<Character> stack=new Stack<>();
        for(char ch:s.toCharArray()){
            if(ch=='*'){
                if(!stack.isEmpty()){
                    stack.pop();
                }
            } else{
                stack.push(ch);
            }
        }
        StringBuilder result=new StringBuilder();
        for(char ch:stack){
            result.append(ch);
        }
        return result.toString();
    }
}*/