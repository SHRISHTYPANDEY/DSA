class Solution {
    public long maxProduct(int[] nums) {
        long M = 100000L;
        long first = 0, second = 0; // top two absolute values
        for (int x : nums) {
            long a = Math.abs((long) x);
            if (a > first) {
                second = first;
                first = a;
            } else if (a > second) {
                second = a;
            }
        }
        return M * first * second;
    }
}