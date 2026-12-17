class Solution {
    public int countPrimeSetBits(int left, int right) {
        int countp = 0;
        for(int i=left;i<=right;i++){
            int count = 0;
            int num = i;
            while(num!=0){
                count+=(num&1);
                num=num>>1;
            }
            if(num==1) count+=1;
            if(isPrime(count)) countp++;
        }
        return countp;
        
    }
    public boolean isPrime(int n){
        if(n<2) return false;
        for(int i=2;i*i<=n;i++){
            if(n%i==0) return false;
        }
        return true;
    }
}