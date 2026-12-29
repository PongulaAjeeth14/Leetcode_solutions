import java.util.*;

class Solution {
    public List<List<Integer>> combinationSum2(
            int[] candidates, int target) {

        Arrays.sort(candidates);

        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();

        backtrack(0, candidates, target, current, result);

        return result;
    }

    public void backtrack(int start, int[] candidates,
                          int target, List<Integer> current,
                          List<List<Integer>> result) {

        // Base condition
        if (target == 0) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (int i = start; i < candidates.length; i++) {

            // Skip duplicates at the same level
            if (i > start &&
                candidates[i] == candidates[i - 1]) {
                continue;
            }

            // Stop unnecessary exploration
            if (candidates[i] > target) {
                break;
            }

            // Choose
            current.add(candidates[i]);

            // Explore
            backtrack(i + 1, candidates,
                      target - candidates[i],
                      current, result);

            // Undo
            current.remove(current.size() - 1);
        }
    }
}