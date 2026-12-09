class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] canReplace = new boolean[128][128];
        for (int c = 0; c < 128; c++) {
            canReplace[c][c] = true;
        }
        for (char[] m : mappings) {
            canReplace[m[0]][m[1]] = true;
        }

        char[] sChars = s.toCharArray();
        char[] subChars = sub.toCharArray();
        int n = sChars.length;
        int m = subChars.length;

        for (int i = 0; i <= n - m; i++) {
            boolean match = true;
            for (int j = 0; j < m; j++) {
                if (!canReplace[subChars[j]][sChars[i + j]]) {
                    match = false;
                    break;
                }
            }
            if (match) {
                return true;
            }
        }

        return false;
    }
}