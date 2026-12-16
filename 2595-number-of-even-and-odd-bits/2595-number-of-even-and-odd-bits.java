class Solution {
    public int[] evenOddBit(int n) {
        int[] res = new int[2];
        StringBuilder s = new StringBuilder();        
        while(n>0){
            if(n%2==0){
               s.append('0');
            }
            else{
               s.append('1');
            }
            n=n>>1;
        }
        int even = 0;
        int odd = 0;
        for(int i=0;i<s.length();i++){
            if(i%2==0 && s.charAt(i)=='1'){
                even++;
            }
            else if(i%2!=0&&s.charAt(i)=='1'){
                odd++;
            }
        }
        res[0]=even;
        res[1]= odd;
        return res;
    }
}