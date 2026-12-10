class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();

        Arrays.sort(candidates);

        sequence(candidates, target, 0, res, curr);

        return res;
    }

    public void sequence(int[] candidates, int target, int idx, List<List<Integer>> res, List<Integer> curr) {
        if (target == 0) {
            res.add(new ArrayList<>(curr));
            return;
        }

        if (idx == candidates.length) {
            return;
        }

        int start = idx;

        for (int i = start; i < candidates.length; i++) {
            if (i > start && candidates[i] == candidates[i - 1]) {
                continue;
            }

            if (candidates[i] > target) {
                break;
            }

            curr.add(candidates[i]);
            sequence(candidates, target - candidates[i], i + 1, res, curr);

            //backtrack
            curr.remove(curr.size() - 1);
        }
    }

}