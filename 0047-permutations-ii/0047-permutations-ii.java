class Solution {
    public List<List<Integer>> permuteUnique(int[] arr) {
    List<List<Integer>> res = new ArrayList<>();
    recurPermute(0,arr,res);
    return res;
    }
    public static void recurPermute(int idx,int[] arr,List<List<Integer>> res){
        if(idx == arr.length){
            ArrayList<Integer> list = new ArrayList<>();
            for(int a: arr){
                list.add(a);
            }
            res.add(new ArrayList<>(list));
            return;
        }
         HashSet<Integer> set = new HashSet<>();
        for(int i = idx;i<arr.length;i++){
             if (set.contains(arr[i])) {
                continue;
            }

            set.add(arr[i]);
            swap(arr,idx,i);
            recurPermute(idx+1,arr,res);
            swap(arr,idx,i);
        }
    }
    public static void swap(int[] arr,int i,int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}