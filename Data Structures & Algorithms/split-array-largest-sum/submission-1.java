class Solution {
    public int splitArray(int[] nums, int k) {
        int l = 0;
        int r = 0;

        for (int n : nums) {
            l = Math.max(l, n);
            r += n;
        }

        int res = 0;

        while (l <= r) {
            int m = l + (r - l) / 2;

            if (canSplit(nums, k, m)) {
                r = m - 1;
                res = m;
            } else {
                l = m + 1;
            }
        }

        return res;
    }

    public boolean canSplit(int[] nums, int k, int sum) {
        int subArr = 1;
        int curSum = 0;

        for (int n : nums) {
            if (curSum + n > sum) {
                subArr++;
                curSum = 0;
            }

            curSum += n;
        }

        return subArr <= k;
    }
}