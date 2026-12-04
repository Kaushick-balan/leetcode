class Solution {
    public int[] findPeakGrid(int[][] mat) {
        int low = 0;
        int high = mat.length - 1;

        while (low < high) {
            int mid = low + (high - low) / 2;
            int maxCol = getMaxIndex(mat[mid]);

            // Compare the row's maximum with the element directly below it
            if (mat[mid][maxCol] > mat[mid + 1][maxCol]) {
                // A peak exists in the upper half (including mid)
                high = mid;
            } else {
                // A peak exists in the lower half (excluding mid)
                low = mid + 1;
            }
        }

        // When low == high, we've narrowed it down to a row guaranteed to have a peak
        return new int[]{low, getMaxIndex(mat[low])};
    }

    // Helper to find the column index of the maximum element in a given row
    private int getMaxIndex(int[] row) {
        int maxIdx = 0;
        for (int i = 1; i < row.length; i++) {
            if (row[i] > row[maxIdx]) {
                maxIdx = i;
            }
        }
        return maxIdx;
    }
}
