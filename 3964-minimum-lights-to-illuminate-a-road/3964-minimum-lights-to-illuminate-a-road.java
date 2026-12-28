
class Solution {
    public int minLights(int[] lights) {

        int n = lights.length;

        int[] diff = new int[n + 1];

        // Step 1: Mark the illumination ranges
        for (int i = 0; i < n; i++) {

            int v = lights[i];

            if (v > 0) {

                int left = Math.max(0, i - v);
                int right = Math.min(n, i + v + 1);

                diff[left]++;
                diff[right]--;
            }
        }

        // Step 2: Add sentinel
        diff[n]++;

        // Step 3: Calculate prefix sum and count dark segments
        int isLit = 0;
        int count = 0;
        int ans = 0;

        for (int i = 0; i <= n; i++) {

            isLit += diff[i];

            if (isLit > 0) {

                ans += (count + 2) / 3;
                count = 0;

            } else {
                count++;
            }
        }

        return ans;
    }
}
