class Solution {
    public int[] singleNumber(int[] nums) {
        Map<Integer,Integer> map = new HashMap<>();
        List<Integer> list = new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            if(map.containsKey(nums[i])){
                map.put(nums[i],map.get(nums[i])+1);
            }
            else{
                map.put(nums[i],1);
            }
        }
        for(int ele: map.keySet()){
            if(map.get(ele)==1){
                list.add(ele);
            }
        }
        int[] res = new int[list.size()];
        int k = 0;
        for(int num: list){
            res[k++]=num;

        }
        return res;
    }
}