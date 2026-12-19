class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0;
        for (String word : words) {
            for (char c : word.toCharArray()) {
                if (i<s.length() && s.charAt(i) == c) {
                    i++;
                } else {
                    return false;
                }
            }
            if(i==s.length()) return true;
        }
        return i==s.length();
    }
}