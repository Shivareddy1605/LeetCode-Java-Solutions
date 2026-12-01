class Solution {
    public boolean findMid(int[][] mat, int x, int n, int target) {
        int low = 0;
        int high = n - 1;

        while (low <= high) {
            int mid2 = (low + high) / 2;
            if (mat[x][mid2] == target) {
                return true;
            }
            if (mat[x][mid2] < target) {
                low = mid2 + 1;
            } else {
                high = mid2 - 1;
            }
        }
        return false;
    }

    public boolean searchMatrix(int[][] mat, int target) {
        int m = mat.length;
        int n = mat[0].length;
        int low = 0;
        int high = m - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (mat[mid][0] < target && mat[mid][n - 1] < target) {
                low = mid + 1;
            } else if (mat[mid][0] > target && mat[mid][n - 1] > target) {
                high = mid - 1;
            } else {
                return findMid(mat, mid, n, target);
            }
        }
        return false;
    }
}