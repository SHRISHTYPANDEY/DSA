class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Mark the range covered by each existing bulb
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                diff[Math.max(0, i - v)]++;
                diff[Math.min(n - 1, i + v) + 1]--;
            }
        }

        int active = 0, dark = 0, ans = 0;
        for (int i = 0; i < n; i++) {
            active += diff[i];
            if (active == 0) {
                dark++;
            } else {
                ans += (dark + 2) / 3;  // ceil(dark / 3)
                dark = 0;
            }
        }
        return ans + (dark + 2) / 3;    // trailing dark segment
    }
}