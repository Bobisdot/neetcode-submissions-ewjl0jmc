class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        int l = 1;
        int r = 0;

        for (int p : piles) {
            r = Math.max(r, p);
        }

        while (l < r) {
            int m = l + (r - l) / 2;

            if (isGood(piles, h, m)) {
                r = m;
            } else {
                l = m + 1;
            }
        }

        return r;
    }

    public boolean isGood(int[] piles, int h, int k) {
        long totalHours = 0;

        for (int p : piles) {
            totalHours += p / k;

            if (p % k != 0) {
                totalHours++;
            }
        }

        return totalHours <= h;
    }
}