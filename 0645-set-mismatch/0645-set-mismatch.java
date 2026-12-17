class Solution {
    public int[] findErrorNums(int[] nums) {
        int n = nums.length;
        int[] res = new int[2];
        int xor1 = 0, xor2 = 0;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<n;i++){
            if(map.containsKey(nums[i])){
                map.put(nums[i],map.get(nums[i])+1);
            }
            else{
                map.put(nums[i],1);
            }
            xor1=xor1^(nums[i]);
            xor2 = xor2^(i+1);
        }
        for(int num:map.keySet()){
            if(map.get(num)>1){
                res[0] = num;
            }
        }
        res[1] =res[0]^xor1^xor2;
        return res; 
        
    }
}