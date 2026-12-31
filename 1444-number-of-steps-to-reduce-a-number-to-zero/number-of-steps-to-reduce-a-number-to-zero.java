class Solution {
    public int numberOfSteps(int num) {

        // Base case
        if (num == 0)
            return 0;

        // Even number
        if (num % 2 == 0)
            return 1 + numberOfSteps(num / 2);

        // Odd number
        return 1 + numberOfSteps(num - 1);
    }
}