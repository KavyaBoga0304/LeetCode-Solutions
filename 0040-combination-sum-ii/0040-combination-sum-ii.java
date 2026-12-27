class Solution {
    public List<List<Integer>> combinationSum2(int[] arr, int target) {
         List<List<Integer>> res= new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        Arrays.sort(arr);
        backTrack(arr,target,0,res,temp);
        return res;
    }
        public static void backTrack(int[] arr,int target,int i,List<List<Integer>> res,List<Integer> temp){
        if(target == 0){
            res.add(new ArrayList<>(temp));
            return;
        }
        if(i == arr.length|| arr[i]>target) return;
        temp.add(arr[i]);
        backTrack(arr,target-arr[i],i+1,res,temp);
        temp.remove(temp.size()-1);
        int j = i+1;
        while(j< arr.length && arr[j] == arr[i]) 
        {
            j++;
        }
        backTrack(arr,target,j,res,temp);
    

    }

}