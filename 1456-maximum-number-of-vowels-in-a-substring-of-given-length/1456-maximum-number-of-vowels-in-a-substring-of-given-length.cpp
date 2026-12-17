class Solution {
public:
    int maxVowels(string s, int k) {
        int current = 0;

        for (int i = 0; i < k; i++) {
            if (isVowel(s[i])) {
                current++;
            }
        }

        int best = current;

        for (int i = k; i < (int)s.size(); i++) {
            if (isVowel(s[i])) {
                current++;
            }
            if (isVowel(s[i - k])) {
                current--;
            }
            if (current > best) {
                best = current;
            }
        }

        return best;
    }

private:
    bool isVowel(char c) {
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
    }
};
