class Solution {
    public int kthGrammar(int n, int k) {

        // Base case
        if (n == 1)
            return 0;

        // Calculate total elements and midpoint
        int total = (int) Math.pow(2, n - 1);
        int mid = total / 2;

        // First half
        if (k <= mid) {
            return kthGrammar(n - 1, k);
        }

        // Second half
        else {
            return 1 - kthGrammar(n - 1, k - mid);
        }
    }
}