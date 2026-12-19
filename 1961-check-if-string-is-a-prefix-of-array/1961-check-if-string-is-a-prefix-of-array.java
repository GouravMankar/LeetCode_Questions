class Solution {
    public boolean isPrefixString(String s, String[] words) {

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < words.length; i++) {

            sb.append(words[i]);

            if (sb.length() > s.length()) {
                return false;
            }

            if (!sb.toString().equals(s.substring(0, sb.length()))) {
                return false;
            }

            if (sb.length() == s.length()) {
                return true;
            }
        }

        return false;
    }
}