class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix[0].length-1;
        int i = 0;
        while(i<matrix.length && m>=0)
        {
            if(matrix[i][m]>target)
            {
                m--;
            }
            else if(matrix[i][m] < target)
            {
                i++;
            }
            else
            {
                return true;
            }
        }
        return false;
    }
}