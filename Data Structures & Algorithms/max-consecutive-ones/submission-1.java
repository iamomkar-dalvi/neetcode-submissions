class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        
        int l = nums.length;
        int count = 0;
        int lastMax = 0;
        for(int i =0 ;i < nums.length; i++)
        {
            if(nums[i]== 1)
            {
                count++;
            }
            else
            {
                lastMax = count > lastMax ? count : lastMax;
                count = 0;
            }
        }
        return (lastMax > count ? lastMax : count);
    }
}