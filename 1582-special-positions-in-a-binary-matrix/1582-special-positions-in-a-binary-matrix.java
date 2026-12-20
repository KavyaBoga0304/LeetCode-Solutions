class Solution {
    public int numSpecial(int[][] mat) {
        int n = mat.length;
        int m = mat[0].length;
        int count = 0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
               if(mat[i][j]==1){
                boolean special = true;
                for(int k =0;k<m;k++){
                 if(k!=j && mat[i][k]==1){
                    special = false;
                    break;

                 }
                }
                for(int k = 0;k<mat.length;k++){
                    if(k!=i&&mat[k][j]==1){
                        special = false;
                        break;
                    }
                }
               if(special){
                count++;
                }
            }
           }
        }
        return count;
    }
}