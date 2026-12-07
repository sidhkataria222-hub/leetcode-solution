//1. Check all adjacent string pairs.
//2. If any unresolved pair has strs[i] > strs[i+1], delete the entire column.
//3. Otherwise, keep the column.
//4. If strs[i] < strs[i+1], mark that pair as sorted.
//5. Continue to the next column.

class Solution {
    public int minDeletionSize(String[] strs) {

        int n = strs.length;
        int m = strs[0].length();

        boolean[] sorted = new boolean[n - 1];

        int count = 0;

        for (int col = 0; col < m; col++) {

            boolean delete = false;

            // Check whether this column causes a violation
            for (int row = 0; row < n - 1; row++) {

                if (!sorted[row] &&
                    strs[row].charAt(col) >
                    strs[row + 1].charAt(col)) {

                    delete = true;
                    break;
                }
            }

            // Delete the entire column
            if (delete) {
                count++;
                continue;
            }

            // Update pairs that are now sorted
            for (int row = 0; row < n - 1; row++) {

                if (strs[row].charAt(col) <
                    strs[row + 1].charAt(col)) {

                    sorted[row] = true;
                }
            }
        }

        return count;
    }
}
