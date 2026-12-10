class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int i = 0;
        int j = matrix.length * matrix[0].length - 1;
        while(i <= j){
            int mid = (i + j)/2;
            int rowIdx = mid / matrix[0].length;
            int columnIdx = mid % matrix[0].length;
            if(target == matrix[rowIdx][columnIdx]){
                return true;
            } else if(target < matrix[rowIdx][columnIdx]){
                j = mid - 1;
            } else {
                i = mid + 1;
            }
        }
        return false;
    }
}
