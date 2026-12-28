class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Step 1: Mark ranges of existing bulbs using a difference array
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        // Compute prefix sums to know which positions are currently visible
        boolean[] visible = new boolean[n];
        int activeBulbs = 0;
        for (int i = 0; i < n; i++) {
            activeBulbs += diff[i];
            if (activeBulbs > 0) {
                visible[i] = true;
            }
        }

        // Step 2: Greedily place additional bulbs for remaining invisible spots
        int additionalBulbs = 0;
        int i = 0;
        while (i < n) {
            if (!visible[i]) {
                // Place a new bulb at i + 1 (covers i, i + 1, and i + 2)
                additionalBulbs++;
                i += 3;
            } else {
                i++;
            }
        }

        return additionalBulbs;
    }
}