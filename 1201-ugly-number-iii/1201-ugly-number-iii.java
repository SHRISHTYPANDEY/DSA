class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long A = a, B = b, C = c;

        long ab = lcm(A, B);
        long bc = lcm(B, C);
        long ac = lcm(A, C);
        long abc = lcm(A, bc);

        long low = 1, high = 2_000_000_000L;

        while (low < high) {
            long mid = low + (high - low) / 2;

            long count = mid / A + mid / B + mid / C
                       - mid / ab - mid / bc - mid / ac
                       + mid / abc;

            if (count >= n) {
                high = mid;       // answer mid ho sakta hai, left me dekho
            } else {
                low = mid + 1;    // mid chhota hai, right me jao
            }
        }
        return (int) low;
    }

    private long gcd(long x, long y) {
        return y == 0 ? x : gcd(y, x % y);
    }

    private long lcm(long x, long y) {
        return x / gcd(x, y) * y;   // pehle divide, phir multiply: overflow se bachne ke liye
    }
}