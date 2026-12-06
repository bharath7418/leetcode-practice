class Solution {

    public void check (List<List<Integer>> li, List<Integer> temp, int[] nums){

        if (temp.size()==nums.length){
            li.add(new ArrayList(temp));
        }


        for (int i=0;i<nums.length;i++){

            if (temp.contains(nums[i])){
                continue;
            }

            temp.add(nums[i]);

            check(li,temp,nums);

            temp.remove(temp.size()-1);


        }


    }




    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> li = new ArrayList<>();

        check(li, new ArrayList<>(), nums);
        return li;
        
    }
}