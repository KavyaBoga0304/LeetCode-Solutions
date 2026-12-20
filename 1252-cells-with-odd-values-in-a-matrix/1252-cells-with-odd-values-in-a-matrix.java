class Solution {
    public int oddCells(int m, int n, int[][] indices) {
        int[][] mat = new int[m][n];
        int count = 0;
        for(int i=0;i<indices.length;i++){
            int row = indices[i][0];
            int col = indices[i][1];
            for(int j=0;j<n;j++){
                mat[row][j]+=1;
            }
             for(int j=0;j<m;j++){
                mat[j][col]+=1;
            }
        }
        for(int i=0;i<mat.length;i++){
            for(int j=0;j<mat[0].length;j++){
                if(mat[i][j]%2!=0){
                    count+=1;
                }
            }
        }
        
     return count;   
    }
}