import java.util.*;

class Solution {
    public boolean possibleBipartition(int n, int[][] dislikes) {
        // 1. Build adjacency list for 1-indexed people (1 to n)
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] d : dislikes) {
            adj.get(d[0]).add(d[1]);
            adj.get(d[1]).add(d[0]);
        }

        // 0 = uncolored, 1 = group A, -1 = group B
        int[] color = new int[n + 1];

        // 2. Check every connected component
        for (int i = 1; i <= n; i++) {
            if (color[i] != 0) continue;

            Queue<Integer> queue = new LinkedList<>();
            queue.offer(i);
            color[i] = 1;

            while (!queue.isEmpty()) {
                int curr = queue.poll();
                for (int neighbor : adj.get(curr)) {
                    if (color[neighbor] == 0) {
                        // Assign opposite group to disliked person
                        color[neighbor] = -color[curr];
                        queue.offer(neighbor);
                    } else if (color[neighbor] == color[curr]) {
                        // Conflict found: two people who dislike each other are in the same group
                        return false;
                    }
                }
            }
        }

        return true;
    }
}
