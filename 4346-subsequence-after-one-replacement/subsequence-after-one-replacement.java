class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        int[] pre = new int[n + 1];
        int[] suf = new int[n + 1];

        pre[0] = -1;
        int j = 0;

        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) j++;
            if (j == m) {
                pre[i + 1] = m;
            } else {
                pre[i + 1] = j;
                j++;
            }
        }

        suf[n] = m;
        j = m - 1;

        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) j--;
            if (j < 0) {
                suf[i] = -1;
            } else {
                suf[i] = j;
                j--;
            }
        }

        if (pre[n] != m) return true;

        for (int i = 0; i < n; i++) {
            int left = pre[i];
            int right = suf[i + 1];

            if (left + 1 < right) {
                return true;
            }
        }

        return false;
    }
}