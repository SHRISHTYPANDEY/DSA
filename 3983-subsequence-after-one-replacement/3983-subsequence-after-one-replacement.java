class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();

        // pre[i] = s[0..i-1] match karne ke baad t ka consumed length
        int[] pre = new int[n + 1];
        java.util.Arrays.fill(pre, m + 1);   // m+1 = impossible
        pre[0] = 0;
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) j++;
            if (j == m) break;
            j++;
            pre[i + 1] = j;
        }

        // Already subsequence hai
        if (pre[n] <= m) return true;

        // suf[i] = s[i..n-1] ka match start index in t (right se greedy)
        int[] suf = new int[n + 1];
        java.util.Arrays.fill(suf, -1);      // -1 = impossible
        suf[n] = m;
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) j--;
            if (j < 0) break;
            suf[i] = j;
            j--;
        }

        // i par wildcard: prefix aur suffix ke beech ek slot chahiye
        for (int i = 0; i < n; i++) {
            if (pre[i] < suf[i + 1]) return true;
        }
        return false;
    }
}