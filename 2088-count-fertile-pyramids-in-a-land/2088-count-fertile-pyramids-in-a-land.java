class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int total = countNormal(grid, m, n);
        for (int top = 0, bottom = m - 1; top < bottom; top++, bottom--) {
            int[] temp = grid[top];
            grid[top] = grid[bottom];
            grid[bottom] = temp;
        }
        total += countNormal(grid, m, n);

        return total;
    }

    private int countNormal(int[][] grid, int m, int n) {
        int[] prev = new int[n];
        int count = 0;

        for (int r = m - 1; r >= 0; r--) {
            int[] curr = new int[n];
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 0) {
                    continue;
                }
                if (r == m - 1 || c == 0 || c == n - 1) {
                    curr[c] = 1;
                } else {
                    curr[c] = 1 + Math.min(prev[c - 1], Math.min(prev[c], prev[c + 1]));
                    count += curr[c] - 1;
                }
            }
            prev = curr;
        }

        return count;
    }
}