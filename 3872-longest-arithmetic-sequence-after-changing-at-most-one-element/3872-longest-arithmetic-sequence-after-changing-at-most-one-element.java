class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        left[1] = 2;
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
        }

        right[n - 1] = 1;
        right[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        int ans = 0;
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, left[i]);
            if (i < n - 1) {
                ans = Math.max(ans, left[i] + 1);
            }
            if (i > 0) {
                ans = Math.max(ans, right[i] + 1);
            }
        }

        for (int p = 1; p < n - 1; p++) {
            int diff = nums[p + 1] - nums[p - 1];
            if ((diff & 1) != 0) {
                continue;
            }
            int d = diff / 2;
            int lenLeft = (p - 1 >= 1 && nums[p - 1] - nums[p - 2] == d) ? left[p - 1] : 1;
            int lenRight = (p + 1 <= n - 2 && nums[p + 2] - nums[p + 1] == d) ? right[p + 1] : 1;
            ans = Math.max(ans, lenLeft + 1 + lenRight);
        }

        return ans;
    }
}