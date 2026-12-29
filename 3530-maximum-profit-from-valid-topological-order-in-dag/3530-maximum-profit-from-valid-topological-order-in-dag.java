class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        if (edges.length == 0) {
            int[] sorted = score.clone();
            Arrays.sort(sorted);
            int total = 0;
            for (int i = 0; i < n; i++) {
                total += sorted[i] * (i + 1);
            }
            return total;
        }
        int[] prereq = new int[n];
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            prereq[v] |= (1 << u);
        }

        int fullMask = (1 << n) - 1;
        int[] dp = new int[1 << n];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < fullMask; mask++) {
            int currProfit = dp[mask];
            if (currProfit == -1) {
                continue; // Unreachable state
            }

            int pos = Integer.bitCount(mask) + 1;
            int remaining = fullMask ^ mask;

            while (remaining != 0) {
                int bit = remaining & -remaining;
                remaining ^= bit;
                int v = Integer.numberOfTrailingZeros(bit);

                if ((mask & prereq[v]) == prereq[v]) {
                    int nextMask = mask | bit;
                    int nextProfit = currProfit + pos * score[v];
                    if (nextProfit > dp[nextMask]) {
                        dp[nextMask] = nextProfit;
                    }
                }
            }
        }

        return dp[fullMask];
    }
}