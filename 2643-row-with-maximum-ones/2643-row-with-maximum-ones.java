class Solution {
    public int[] rowAndMaximumOnes(int[][] mat) {
        int max = 0;
        int index = 0;
        int n = mat[0].length;
        for(int i=0;i<mat.length;i++){
            int count = 0;
            for(int j=0;j<mat[0].length;j++){
                if(mat[i][j]==1){
                    count++;
                }
            }
            if(count>max){
                max = count;
                index = i;
            }
           
        }
        int[] ans = new int[2];
        ans[0] = index;
        ans[1] = max;
    
     return ans;   
    }
}