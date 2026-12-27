
class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        boolean[] light = new boolean[101];

        // Toggle the bulb state
        for (int bulb : bulbs) {
            light[bulb] = !light[bulb];
        }

        // Collect bulbs that are ON
        List<Integer> ans = new ArrayList<>();

        for (int i = 1; i <= 100; i++) {
            if (light[i]) {
                ans.add(i);
            }
        }

        return ans;
    }
}
