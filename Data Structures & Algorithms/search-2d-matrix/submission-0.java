class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int l = 0;
        int r = rows*cols-1;
        while(l<=r){
            int m = (r+l)/2;

            int row = m/cols;
            int col = m%cols;

            int midval = matrix[row][col];
            if(midval==target){
                return true;

            }else if(midval<target){
                l = m+1;
            }else{
                r = m-1;
            }
        }
        return false;
    }
}
