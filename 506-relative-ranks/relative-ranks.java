import java.util.*;

class Solution {
    public String[] findRelativeRanks(int[] score) {
        int n = score.length;
        String[] result = new String[n];

        // Pair each score with its original index
        int[][] indexedScores = new int[n][2];
        for (int i = 0; i < n; i++) {
            indexedScores[i][0] = score[i];
            indexedScores[i][1] = i;
        }

        // Sort descending by score
        Arrays.sort(indexedScores, (a, b) -> Integer.compare(b[0], a[0]));

        for (int rank = 0; rank < n; rank++) {
            int originalIdx = indexedScores[rank][1];
            if (rank == 0) {
                result[originalIdx] = "Gold Medal";
            } else if (rank == 1) {
                result[originalIdx] = "Silver Medal";
            } else if (rank == 2) {
                result[originalIdx] = "Bronze Medal";
            } else {
                result[originalIdx] = String.valueOf(rank + 1);
            }
        }

        return result;
    }
}
