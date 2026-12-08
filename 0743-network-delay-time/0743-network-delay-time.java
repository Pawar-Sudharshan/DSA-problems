class Solution {
    class Node {
        int node;
        int cost;

        Node(int n, int c) {
            this.node = n;
            this.cost = c;
        }
    }

    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<int[]>> adj = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < times.length; i++) {
            int u = times[i][0];
            int v = times[i][1];
            int w = times[i][2];

            adj.get(u).add(new int[]{v, w});
        }

        PriorityQueue<Node> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a.cost, b.cost)
        );

        int[] ans = new int[n + 1];
        Arrays.fill(ans, Integer.MAX_VALUE);
        ans[k] = 0;

        pq.offer(new Node(k, 0));

        while (!pq.isEmpty()) {
            Node curr = pq.poll();

            if (curr.cost > ans[curr.node]) {
                continue;
            }

            for (int[] x : adj.get(curr.node)) {
                int newCost = curr.cost + x[1];

                if (newCost < ans[x[0]]) {
                    ans[x[0]] = newCost;
                    pq.offer(new Node(x[0], newCost));
                }
            }
        }

        int res = 0;

        for (int i = 1; i <= n; i++) {
            if (ans[i] == Integer.MAX_VALUE) {
                return -1;
            }

            res = Math.max(res, ans[i]);
        }

        return res;
    }
}