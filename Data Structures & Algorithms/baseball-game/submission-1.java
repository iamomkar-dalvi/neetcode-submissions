class Solution {
    public int calPoints(String[] operations) {
        
        Stack<Integer> st = new Stack<Integer>();
        int res = 0;
        for(int i =0; i < operations.length; i++)
        {
            if(operations[i].equals("+"))
            {
                int top = st.pop();
                int newTop = st.peek()+ top;
                st.push(top);
                st.push(newTop);
            }
            else if (operations[i].equals("C"))
            {
                st.pop();
            }
            else if (operations[i].equals("D"))
            {
                st.push(st.peek()*2);
            }
            else {
                st.push(Integer.parseInt(operations[i]));
            }
        }

        for(int i : st)
        {
            res+=i;
        }

        return res;
    }
}