class Solution {
    class Node {
        int r;
        int c;

        Node(int r, int c) {
            this.r = r;
            this.c = c;
        }
    }

    public int orangesRotting(int[][] grid) {
        int fresh = 0;
        Queue<Node> q = new LinkedList<>();
        int n = grid.length;
        int m = grid[0].length;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 1) {
                    fresh++;
                }

                if (grid[i][j] == 2) {
                    q.offer(new Node(i, j));
                }
            }
        }

        if (fresh == 0) {
            return 0;
        }

        int time = 0;

        int[][] directions = {
            {-1, 0},
            {1, 0},
            {0, -1},
            {0, 1}
        };

        while (!q.isEmpty()) {
            int size = q.size();
            boolean rotted = false;

            for (int i = 0; i < size; i++) {
                Node curr = q.poll();

                for (int[] d : directions) {
                    int r = curr.r + d[0];
                    int c = curr.c + d[1];

                    if (r >= 0 && r < n && c >= 0 && c < m && grid[r][c] == 1) {
                        grid[r][c] = 2;
                        fresh--;
                        q.offer(new Node(r, c));
                        rotted = true;
                    }
                }
            }

            if (rotted) {
                time++;
            }
        }

        return fresh == 0 ? time : -1;
    }
}