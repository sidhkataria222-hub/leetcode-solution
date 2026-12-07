
class Solution {
    public int minDeletionSize(String[] strs) {

        int n = strs.length;
        int m = strs[0].length();

        int[] dp = new int[m];

        Arrays.fill(dp, 1);

        int maxLen = 1;

        for (int j = 0; j < m; j++) {

            for (int i = 0; i < j; i++) {

                boolean valid = true;

                // Check all rows
                for (int row = 0; row < n; row++) {

                    if (strs[row].charAt(i) >
                        strs[row].charAt(j)) {

                        valid = false;
                        break;
                    }
                }

                // Update DP
                if (valid) {
                    dp[j] = Math.max(
                        dp[j],
                        dp[i] + 1
                    );
                }
            }

            maxLen = Math.max(maxLen, dp[j]);
        }

        return m - maxLen;
    }
}
