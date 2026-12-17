class Solution {
    public int binaryGap(int n) {
    StringBuilder s = new StringBuilder();
    while(n>0){
        if(n%2==0) s.append('0');
        else s.append('1');
        n=n>>1;
    }
    s.reverse();
    int l =0;
    int r = 0;
    int maxGap = 0;
    while(r<s.length()){
        if(s.charAt(r)=='1'){
            if(l!=r){
                maxGap = Math.max(maxGap,r-l);
            }
        l= r;
        }
        r++;
    }
     
    return maxGap;
        
    }
}