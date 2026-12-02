class Solution {
    public int findRow(int mat[][],int mid,int m){
        int max=0;
        int row=0;
        for(int i=0;i<=m;i++){
            if(max<mat[i][mid]){
                max=mat[i][mid];
                row=i;
            }
        }
        return row; 
    }
    public int[] findPeakGrid(int[][] mat) {
        int m=mat.length-1;
        int n = mat[0].length-1;

        int low=0;
        int high=n;
        while(low<=high){
            int mid=(low+high)/2;
            int row=findRow(mat,mid,m);
            int right = mid < n ? mat[row][mid+1] : -1; 
            int left = mid > 0 ? mat[row][mid-1] : -1; 

            if(left<mat[row][mid] && right<mat[row][mid]){
                return new int[] {row,mid};
            }else{
                if(left>mat[row][mid]){
                    high=mid-1;
                }else{
                    low=mid+1;
                }
            }
        }
        return new int[] {-1,-1};
    }
}