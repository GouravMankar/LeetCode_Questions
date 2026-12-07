
class Solution {
    public int minimumBuckets(String hamsters) {
        StringBuilder sb = new StringBuilder(hamsters);
        int count = 0;

        for (int i = 0; i < sb.length(); i++) {

            if (sb.charAt(i) == 'H') {

                // Already fed by the left bucket
                if (i > 0 && sb.charAt(i - 1) == 'B') {
                    continue;
                }

                // Prefer placing bucket on the right
                if (i < sb.length() - 1 && sb.charAt(i + 1) == '.') {
                    sb.setCharAt(i + 1, 'B');
                    count++;
                }

                // Otherwise place bucket on the left
                else if (i > 0 && sb.charAt(i - 1) == '.') {
                    sb.setCharAt(i - 1, 'B');
                    count++;
                }

                // No available position
                else {
                    return -1;
                }
            }
        }

        return count;
    }
}
