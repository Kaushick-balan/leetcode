class Solution {
    public int numRabbits(int[] answers) {
        int totalRabbits = 0;
        // Constraints specify 0 <= answers[i] < 1000
        int[] count = new int[1000];

        for (int ans : answers) {
            // If this is the first rabbit of a new color group, add the full group size (ans + 1)
            if (count[ans] % (ans + 1) == 0) {
                totalRabbits += ans + 1;
            }
            count[ans]++;
        }

        return totalRabbits;
    }
}
