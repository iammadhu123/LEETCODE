class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();

        findSubsets(result, current, nums, 0);

        return result;
    }

    public List<List<Integer>> findSubsets(List<List<Integer>> result, List<Integer> current, int[] nums, int index) {

        //base case
        if(index == nums.length) {
            result.add(new ArrayList<>(current));
            return result;
        }

        //take
        current.add(nums[index]);
        findSubsets(result, current, nums, index+1);

        //backtrack
        current.remove(current.size()-1);

        //not take
        findSubsets(result, current, nums, index+1);

        return result;
    }
}