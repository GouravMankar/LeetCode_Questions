
class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long[] prefix = new long[n];
        long[] suffix = new long[n];

        long sum = 0;

        // Prefix sum
        for (int i = 0; i < n; i++) {
            sum += nums[i];
            prefix[i] = sum;
        }

        sum = 0;

        // Suffix sum
        for (int i = n - 1; i >= 0; i--) {
            sum += nums[i];
            suffix[i] = sum;
        }

        int index = 0;
        long result = Long.MAX_VALUE;

        for (int i = 0; i < n; i++) {

            long sum1 = prefix[i] / (i + 1);

            long sum2 = 0;

            if (i != n - 1) {
                sum2 = suffix[i + 1] / (n - i - 1);
            }

            long diff = Math.abs(sum1 - sum2);

            if (diff < result) {
                result = diff;
                index = i;
            }
        }

        return index;
    }
}
