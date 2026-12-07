class Solution {
    public int[] replaceElements(int[] arr) {

        int iMax = arr[arr.length-1];
        arr[arr.length-1] = -1;
        for(int i = arr.length -2; i >= 0; i--)
        {
            if(arr[i]> iMax)
            {
                int temp = iMax;
                iMax = arr[i];
                arr[i] = temp;
            }
            else
            {
                arr[i] = iMax;
            }
        }

        return arr;
    }
}