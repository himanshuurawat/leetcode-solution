class Solution {
    public String predictPartyVictory(String senate) {
        int n = senate.length();
        int[] radiant = new int[n];
        int[] dire = new int[n];
        int rCount = 0;
        int dCount = 0;

        for (int i = 0; i < n; i++) {
            if (senate.charAt(i) == 'R') {
                radiant[rCount++] = i;
            } else {
                dire[dCount++] = i;
            }
        }

        int rHead = 0;
        int dHead = 0;

        while (rHead < rCount && dHead < dCount) {
            int r = radiant[rHead++];
            int d = dire[dHead++];

            if (r < d) {
                radiant[rCount++] = r + n;
            } else {
                dire[dCount++] = d + n;
            }
        }

        return rHead < rCount ? "Radiant" : "Dire";
    }
}
