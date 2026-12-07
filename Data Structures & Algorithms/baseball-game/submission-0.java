class Solution {
    public int calPoints(String[] operations) {
        
        List<Integer> list = new ArrayList<>();
        int res = 0;
        for(int i =0; i < operations.length; i ++)
        {
            int n = list.size();
            if(operations[i].equals("+"))
            {
                list.add(list.get(n-1) + list.get(n-2));
            }
            else if(operations[i].equals("C"))
            {
                list.remove(n-1);
            }
            else if (operations[i].equals("D"))
            {
                list.add(list.get(n-1)*2);
            }
            else
            {
                list.add(Integer.parseInt(operations[i]));
            }

        }
        for(int n : list)
        {
            res+= n;
        }

        return res;
    }
}