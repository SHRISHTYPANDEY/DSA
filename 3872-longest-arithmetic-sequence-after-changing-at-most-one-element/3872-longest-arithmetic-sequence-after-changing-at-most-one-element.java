class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        // L[i]: longest arithmetic subarray ending at i
        int[] L = new int[n];
        L[0] = 1;
        for (int i = 1; i < n; i++) {
            L[i] = 2;
            if (i >= 2 && nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                L[i] = L[i - 1] + 1;
            }
        }

        // R[i]: longest arithmetic subarray starting at i
        int[] R = new int[n];
        R[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            R[i] = 2;
            if (i + 2 < n && nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                R[i] = R[i + 1] + 1;
            }
        }

        int ans = 0;
        for (int x : L) ans = Math.max(ans, x); // no replacement

        for (int i = 0; i < n; i++) {
            // Case 1: replace i, extend left run
            if (i >= 1) ans = Math.max(ans, L[i - 1] + 1);

            // Case 2: replace i, extend right run
            if (i + 1 < n) ans = Math.max(ans, R[i + 1] + 1);

            // Case 3: replace i, join left and right
            if (i >= 1 && i <= n - 2) {
                int diff = nums[i + 1] - nums[i - 1];
                if (diff % 2 == 0) {
                    int d = diff / 2;
                    int left = (i >= 2 && nums[i - 1] - nums[i - 2] == d) ? L[i - 1] : 1;
                    int right = (i + 2 < n && nums[i + 2] - nums[i + 1] == d) ? R[i + 1] : 1;
                    ans = Math.max(ans, left + 1 + right);
                }
            }
        }

        return ans;
    }
}