class Solution {
    public boolean hasAlternatingBits(int n) {
        StringBuilder s = new StringBuilder();
        while(n!=0){
            if(n%2==0){
                s.append('0');
            }
            else{
                s.append('1');
            }
            n=n>>1;
        }
        s.reverse();
        for(int i=0;i<s.length()-1;i++){
            if((s.charAt(i)^s.charAt(i+1))==1){
                continue;
            }
            else{
                return false;
            }

        }
        return true;
    }
}