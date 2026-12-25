
class Solution {
    public int flipLights(int n, int presses) {
        if (presses == 0) return 1;

        n = Math.min(n, 6);

        Set<Integer> set = new HashSet<>();

        for (int mask = 0; mask < 16; mask++) {

            int count = Integer.bitCount(mask);

            if (count > presses) continue;

            if ((presses - count) % 2 != 0) continue;

            int state = (1 << n) - 1;

            // Button 1: Flip all bulbs
            if ((mask & 1) != 0) {
                state ^= (1 << n) - 1;
            }

            // Button 2: Flip even bulbs
            if ((mask & 2) != 0) {
                for (int i = 1; i < n; i += 2) {
                    state ^= (1 << i);
                }
            }

            // Button 3: Flip odd bulbs
            if ((mask & 4) != 0) {
                for (int i = 0; i < n; i += 2) {
                    state ^= (1 << i);
                }
            }

            // Button 4: Flip bulbs at positions 1, 4, 7...
            if ((mask & 8) != 0) {
                for (int i = 0; i < n; i += 3) {
                    state ^= (1 << i);
                }
            }

            set.add(state);
        }

        return set.size();
    }
}
