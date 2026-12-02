class Solution {
    static class State {
        int node;
        double prob;

        State(int node, double prob) {
            this.node = node;
            this.prob = prob;
        }
    }

    public double maxProbability(int n, int[][] edges, double[] succProb, int start_node, int end_node) {
        // 1. Build undirected weighted adjacency list
        List<List<State>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int i = 0; i < edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            double p = succProb[i];
            graph.get(u).add(new State(v, p));
            graph.get(v).add(new State(u, p));
        }

        // 2. Max-heap ordered by highest probability first
        PriorityQueue<State> maxHeap = new PriorityQueue<>((a, b) -> Double.compare(b.prob, a.prob));
        double[] maxProb = new double[n];
        maxProb[start_node] = 1.0;
        maxHeap.offer(new State(start_node, 1.0));

        while (!maxHeap.isEmpty()) {
            State curr = maxHeap.poll();
            int u = curr.node;
            double p = curr.prob;

            // Early exit: first time popping end_node guarantees maximum probability
            if (u == end_node) {
                return p;
            }

            // Skip outdated entries
            if (p < maxProb[u]) {
                continue;
            }

            for (State neighbor : graph.get(u)) {
                double newProb = p * neighbor.prob;
                if (newProb > maxProb[neighbor.node]) {
                    maxProb[neighbor.node] = newProb;
                    maxHeap.offer(new State(neighbor.node, newProb));
                }
            }
        }

        return 0.0;
    }
}
