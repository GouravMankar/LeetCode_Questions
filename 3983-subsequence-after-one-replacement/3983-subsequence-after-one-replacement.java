
class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int m = s.length();
        int n = t.length();

        if (m > n) {
            return false;
        }

        int i0 = 0; // Without replacement
        int i1 = 0; // With at most one replacement
        int j = 0;  // Pointer for t

        while (i1 < m && j < n) {

            if (s.charAt(i1) == t.charAt(j)) {
                i1++;
            }

            i1 = Math.max(i1, i0 + 1);

            if (s.charAt(i0) == t.charAt(j)) {
                i0++;
            }

            j++;
        }

        return i1 == m;
    }
}
