class Solution {
    public boolean isValid(String s) {
        

        Stack<Character> st = new Stack<Character>();

        for(char val : s.toCharArray())
        {
            if(st.isEmpty())
            {
                st.push(val);
            }
            else{
                if((st.peek() == '[' && val== ']') || (st.peek() == '{' && val== '}') || (st.peek() == '(' && val== ')'))
                {
                    st.pop();
                }
                else
                {
                    st.push(val);
                }
            }
        }

        return st.size() == 0 ? true : false;
    }
}
