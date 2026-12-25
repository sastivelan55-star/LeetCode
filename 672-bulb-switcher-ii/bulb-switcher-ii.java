import java.util.*;

class Solution {
    public int flipLights(int n, int presses) {

        int len = Math.min(n, 6);

        HashSet<Integer> set = new HashSet<>();

        // Try all 16 combinations of buttons.
        for (int mask = 0; mask < 16; mask++) {

            int count = Integer.bitCount(mask);

            // Check whether exactly 'presses' presses are possible.
            if (count > presses || (presses - count) % 2 != 0) {
                continue;
            }

            // Initially, all bulbs are ON.
            int state = (1 << len) - 1;

            // Try the four buttons.
            for (int b = 0; b < 4; b++) {

                if ((mask & (1 << b)) == 0) {
                    continue;
                }

                // Check every bulb.
                for (int i = 0; i < len; i++) {

                    int bulb = i + 1;

                    boolean toggle = false;

                    if (b == 0) {
                        toggle = true;
                    }
                    else if (b == 1 && bulb % 2 == 0) {
                        toggle = true;
                    }
                    else if (b == 2 && bulb % 2 == 1) {
                        toggle = true;
                    }
                    else if (b == 3 && bulb % 3 == 1) {
                        toggle = true;
                    }

                    if (toggle) {
                        state ^= (1 << i);
                    }
                }
            }

            // Store the resulting bulb configuration.
            set.add(state);
        }

        return set.size();
    }
}