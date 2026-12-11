class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> res = new ArrayList<>();

        if(digits.length() == 0) {
            return res; 
        }

        String mapping[] = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
        StringBuilder curr = new StringBuilder();

        findCombinations(digits, mapping, 0, curr, res);

        return res;
    }

    public void findCombinations(String digits, String[] mapping, int idx, StringBuilder curr, List<String> res) {
        if(idx == digits.length()) {
            res.add(curr.toString());
            return;
        }

        int digit = digits.charAt(idx) - '0';
        String letters = mapping[digit];

        for(int i = 0; i<letters.length(); i++) {
            curr.append(letters.charAt(i));
            findCombinations(digits, mapping, idx+1, curr, res);
 
            //backtrack
            curr.deleteCharAt(curr.length()-1);
        }
    }

}