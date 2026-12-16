class Solution {
    public int[] evenOddBit(int n) {
        int[] res = new int[2];
        String s ="";
        while(n>0){
            if(n%2==0){
                s+='0';
            }
            else{
                s+='1';
            }
            n=n>>1;
        }
        String rev="";
        for(int i=s.length()-1;i>=0;i--){
            rev+=s.charAt(i);
        }
        int even = 0;
        int odd = 0;
        for(int i=0;i<rev.length();i++){
            if(i%2==0 && s.charAt(i)=='1'){
                even++;
            }
            else if(i%2!=0&&s.charAt(i)=='1'){
                odd++;
            }
            else{
                continue;
            }  
        }
        res[0]=even;
        res[1]= odd;
        return res;
    }
}