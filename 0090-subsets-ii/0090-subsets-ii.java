class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();

        Arrays.sort(nums);

        findSubsets(result, curr, nums, 0);
        return result;
    }

    public void findSubsets(List<List<Integer>> result, List<Integer> curr, int nums[], int i) {

        //base case
        if(i == nums.length) {
            result.add(new ArrayList<>(curr));
            return;
        }

        //take
        curr.add(nums[i]);
        findSubsets(result, curr, nums, i+1);

        //backtrack
        curr.remove(curr.size()-1);

        //check duplicate
        int index = i+1;
        while(index < nums.length && nums[i] == nums[index]) {
            index++;
        }

        //not take
        findSubsets(result, curr, nums, index);
    } 
}

//1. sort the arr
//2. nums[i] == nums[i+1] =>after exclude, don't include