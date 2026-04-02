class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer>st=new Stack<>();
        for(String token:tokens){
            if(isOperator(token)){
                int b=st.pop();
                int a=st.pop();
                int result=0;
                if(token.equals("+")) result=a+b;
                else if(token.equals("-"))result=a-b;
                else if(token.equals("*")) result=a*b;
                else{
                    if(b==0) result=0;
                    else  result=a/b;

                }
                st.push(result);


            }
            
            else{
                st.push(Integer.parseInt(token));
            }
        }
        return st.pop();
        
    }
    static boolean isOperator(String s){
        return s.equals("+")||s.equals("-")||s.equals("*")||s.equals("/");
    }
}
