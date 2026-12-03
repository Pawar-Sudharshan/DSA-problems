class Solution {
    class Node {
        int node;
        double cost;

        Node(int node, double cost) {
            this.node = node;
            this.cost = cost;
        }
    }

    public double maxProbability(int n, int[][] edges, double[] succProb, int start_node, int end_node) {
        List<List<Node>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            double w = succProb[i];

            adj.get(u).add(new Node(v, w));
            adj.get(v).add(new Node(u, w));
        }

        double[] ans = new double[n];
        Arrays.fill(ans, -1);
        ans[start_node] = 1;

        PriorityQueue<Node> pq = new PriorityQueue<>(
            (a, b) -> Double.compare(b.cost, a.cost)
        );

        pq.offer(new Node(start_node, 1));

        while (!pq.isEmpty()) {
            Node curr = pq.poll();

            if (curr.cost < ans[curr.node]) {
                continue;
            }

            for (Node next : adj.get(curr.node)) {
                double newProb = curr.cost * next.cost;

                if (newProb > ans[next.node]) {
                    ans[next.node] = newProb;
                    pq.offer(new Node(next.node, newProb));
                }
            }
        }

        return ans[end_node] == -1 ? 0 : ans[end_node];
    }
}