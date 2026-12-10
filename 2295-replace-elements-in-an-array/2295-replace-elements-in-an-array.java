class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int[] pos = new int[1_000_001];
        for (int i = 0; i < nums.length; i++) {
            pos[nums[i]] = i;
        }

        for (int[] op : operations) {
            int idx = pos[op[0]];
            nums[idx] = op[1];
            pos[op[1]] = idx;
        }

        return nums;
    }
}