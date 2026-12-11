class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();

        findCombination(k, n, 1, res, curr);

        return res;
    } 

    public void findCombination(int k, int n, int i, List<List<Integer>> res, List<Integer> curr) {
        //base case
        if (n == 0) {
            if (curr.size() == k) {
                res.add(new ArrayList<>(curr));
            }
            return;
        }

        if (i > 9 || i > n || curr.size() == k) {
            return;
        }

        //take
        curr.add(i);
        findCombination(k, n-i, i+1, res, curr);

        //backtrack
        curr.remove(curr.size()-1);

        findCombination(k, n, i+1, res, curr);
    }
}