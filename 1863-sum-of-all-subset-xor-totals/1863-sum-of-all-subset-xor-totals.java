class Solution {
    public int subsetXORSum(int[] nums) {
        int n = nums.length;
        int total=0;
        int subsets = 1<<n;
        for(int num=0;num<subsets;num++){
            int xor = 0;
            for(int i=0;i<n;i++){
                if((num&(1<<i))!=0){
                   xor=xor^nums[i];
                }
            }
           
            total+=xor;
        }
        return total;   
    }
}