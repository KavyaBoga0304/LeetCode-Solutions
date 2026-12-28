class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList();
 
        List<Integer> ds = new ArrayList<>();
        boolean[] map= new boolean[nums.length];
        recurPermute(nums,ds,map,res);
        return res;
        
    }
    public static void recurPermute(int[] nums,List<Integer> ds,boolean[] map,List<List<Integer>> res){
        if(ds.size() == nums.length){
            res.add(new ArrayList<Integer>(ds));
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(map[i] == false){
            ds.add(nums[i]);
            map[i] = true;
            recurPermute(nums,ds,map,res);
            ds.remove(ds.size()-1);
            map[i] = false;
            }
        }
    }
}