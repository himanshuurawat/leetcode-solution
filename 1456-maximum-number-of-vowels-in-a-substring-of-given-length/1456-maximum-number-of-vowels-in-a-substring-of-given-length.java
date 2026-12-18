class Solution {
    public int maxVowels(String s, int k) {
        int current = 0;

        for (int i = 0; i < k; i++) {
            if (isVowel(s.charAt(i))) {
                current++;
            }
        }

        int best = current;

        for (int i = k; i < s.length(); i++) {
            if (isVowel(s.charAt(i))) {
                current++;
            }
            if (isVowel(s.charAt(i - k))) {
                current--;
            }
            if (current > best) {
                best = current;
            }
        }

        return best;
    }

    private boolean isVowel(char c) {
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
    }
}
