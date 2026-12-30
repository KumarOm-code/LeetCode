class Solution {
    public int[] sortedSquares(int[] arr) {
        for(int i = 0; i<arr.length; i++)
        {
            arr[i] *= arr[i];
        }
        for(int j = 0; j<arr.length; j++)
        {
            int mindex = j;
            for(int k = j+1; k<arr.length; k++)
            {
                if(arr[k] < arr[mindex])
                {
                    mindex = k;
                }
            }
            int temp = arr[mindex];
            arr[mindex] = arr[j];
            arr[j] = temp;
        }
        return arr;
    }
}