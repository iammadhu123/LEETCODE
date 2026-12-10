class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();

        solve(res, candidates, target, curr, 0);

        return res;
    }

    public void solve(List<List<Integer>> res, int[] candidates, int target, List<Integer> curr, int idx) {
        if (target == 0) {
            res.add(new ArrayList<>(curr));
            return;
        }

        // No candidates left
        if (idx == candidates.length) {
            return;
        }

        //take
        if (candidates[idx] <= target) {
            curr.add(candidates[idx]);

            solve(res, candidates, target - candidates[idx], curr, idx);

            //backtrack
            curr.remove(curr.size() - 1);
        }

        //not take
        solve(res, candidates, target, curr, idx + 1);
    }
}