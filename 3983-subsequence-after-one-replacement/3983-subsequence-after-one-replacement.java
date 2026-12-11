class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }
        int[] left = new int[n + 1];
        left[0] = 0;
        int j = 0;
        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            while (j < m && t.charAt(j) != c) {
                j++;
            }
            if (j < m) {
                j++;
                left[i + 1] = j;
            } else {
                left[i + 1] = m + 1;
            }
        }
        int r = m;
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            if (left[i] < r) {
                return true;
            }
            char c = s.charAt(i);
            while (j >= 0 && t.charAt(j) != c) {
                j--;
            }
            if (j >= 0) {
                r = j;
                j--;
            } else {
                break;
            }
        }

        return false;
    }
}