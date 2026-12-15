class Solution {
    public int hammingDistance(int x, int y) {
        int xor = x^y;
        int count = 0;
        while(xor!=0){
           count+=(xor&1);
           xor = xor>>1; 
         }
         if(xor==1) count+=1;
        return count;
        
    }
}