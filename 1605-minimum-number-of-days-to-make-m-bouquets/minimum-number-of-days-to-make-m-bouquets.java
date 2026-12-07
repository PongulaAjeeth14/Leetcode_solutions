class Solution {
    public int minDays(int[] bloomDay, int m, int k) {

        if ((long) m * k > bloomDay.length)
            return -1;

        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;

        for (int flower : bloomDay) {
            low = Math.min(low, flower);
            high = Math.max(high, flower);
        }

        while (low < high) {

            int mid = low + (high - low) / 2;

            if (isPossible(bloomDay, m, k, mid)) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }

    public boolean isPossible(int[] arr, int m,
                              int k, int day) {

        int count = 0;
        int bouquets = 0;

        for (int flower : arr) {

            if (flower <= day) {
                count++;

                if (count == k) {
                    bouquets++;
                    count = 0;
                }

                if (bouquets == m)
                    return true;

            } else {
                count = 0;
            }
        }

        return false;
    }
}