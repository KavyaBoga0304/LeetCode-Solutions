class Solution {
    public List<List<Integer>> subsets(int[] arr) {
        List<List<Integer>> res = new ArrayList<>();
        findSubsets(0,arr,new ArrayList<>(),res);
        return res;

        
    }
    public static void findSubsets(int idx,int[] arr,List<Integer> list,List<List<Integer>> res){
        int n = arr.length;
        if(idx==n){
            res.add(new ArrayList<>(list));
            return;
        }
        list.add(arr[idx]);
        findSubsets(idx+1,arr,list,res);
        list.remove(list.size()-1);
        findSubsets(idx+1,arr,list,res);
    }
}