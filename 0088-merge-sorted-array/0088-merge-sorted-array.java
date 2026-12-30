class Solution {
    public void merge(int[] arr, int m, int[] brr, int n) {
        int[] crr = new int[m+n];
        
        int j = 0;
        while(j<m)
        {
            if(arr[j] == 0)
            {
                j++;
                continue;
            }
            crr[j] = arr[j];
            j++;
        }
        int k = 0;
        while(k<n)
        {
            crr[j] = brr[k];
            j++;
            k++;
        }

        Arrays.sort(crr);
        for(int i = 0; i<m+n; i++)
        {
            arr[i] = crr[i];
        }
    }
}