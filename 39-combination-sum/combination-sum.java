class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        int index =0;
        // List<Integer> list = new ArrayList<>(); it is taken extra one second
        backtrack(nums,target,index,new ArrayList<>(),ans);
        return ans;
    }

    public static void backtrack(int[] nums,int target,int index,List<Integer> list, List<List<Integer>> ans){
        if (target<=0){
            if (target==0){
                ans.add(new ArrayList<>(list));
            }
            return;
        }
        for (int i=index;i<nums.length;i++){
            list.add(nums[i]);
            backtrack(nums,target-nums[i],i,list,ans);
            list.remove(list.size()-1);
        }

    }

}