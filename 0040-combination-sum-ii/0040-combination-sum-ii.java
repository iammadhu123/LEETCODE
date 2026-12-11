class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();

        Arrays.sort(candidates);

        sequence(candidates, target, 0, res, curr);

        return res;
    }

    public void sequence(int[] candidates, int target, int i, List<List<Integer>> res, List<Integer> curr) {
        //base case
        if (target == 0) {
            res.add(new ArrayList<>(curr));
            return;
        }

        if (i == candidates.length) {
            return;
        }

        

        //take
        if (candidates[i] <= target) {
            curr.add(candidates[i]);
            sequence(candidates, target - candidates[i], i + 1, res, curr);

            //backtarack
            curr.remove(curr.size() - 1);
        }

        // curr.add(candidates[i]); 
        // sequence(candidates, target-candidates[i], i+1, res, curr);

        // //backtarack
        // curr.remove(curr.size()-1);

        //skip duplicate
        int idx = i + 1;
        while (idx < candidates.length && candidates[i] == candidates[idx]) {
            idx++;
        }

        //not take
        sequence(candidates, target, idx, res, curr);

    }

}