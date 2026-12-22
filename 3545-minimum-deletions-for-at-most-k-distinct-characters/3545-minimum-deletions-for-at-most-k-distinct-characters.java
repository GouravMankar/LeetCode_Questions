class Solution {
    public int minDeletion(String s, int k) {

        int[] freq = new int[26];

        // Count frequencies
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        // Store non-zero frequencies
        ArrayList<Integer> list = new ArrayList<>();

        for (int count : freq) {
            if (count > 0) {
                list.add(count);
            }
        }

        // Already at most k distinct characters
        if (list.size() <= k) {
            return 0;
        }

        // Sort frequencies in ascending order
        Collections.sort(list);

        int deletions = 0;
        int remove = list.size() - k;

        // Remove the smallest frequencies
        for (int i = 0; i < remove; i++) {
            deletions += list.get(i);
        }

        return deletions;
    }
}
