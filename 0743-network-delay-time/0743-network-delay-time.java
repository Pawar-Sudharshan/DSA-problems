class Solution {
    class Node{
        int node ;
        int cost;
        Node(int n , int c){
            this.node= n;
            this.cost =c;
        }
    }
    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<int[]>> adj = new ArrayList<>();
        // int n = times.length;
        for(int i = 0 ; i < n+1 ;i++) adj.add(new ArrayList<>());
        for(int list[] : times){
            int u = list[0];
            int v = list[1];
            int w = list[2];
            adj.get(u).add(new int[]{v,w});
        } 
        int[] ans = new int[n+1];
        // for(int i = 0 ; i < n ; i++) ans =
        Arrays.fill(ans , Integer.MAX_VALUE);
        PriorityQueue<Node> pq =new PriorityQueue<>((a,b)->Integer.compare(a.cost,b.cost));
        pq.offer(new Node(k,0));
        ans[k] = 0;
        while(!pq.isEmpty()){
            Node curr = pq.poll();
            if(curr.cost > ans[curr.node] ) continue;
            for(int[] list : adj.get(curr.node)){
                int next = list[0];
                int weight = list[1];
                if(curr.cost+ weight < ans[next]){
                    ans[next] = curr.cost + weight ;
                    pq.offer(new Node(next,curr.cost+weight));
                }
            }

        }
        int res = 0;
        for(int i =1; i <= n ; i++) {
            if(ans[i] == Integer.MAX_VALUE) return -1;
            res=Math.max(ans[i],res);
        }
        return res;

    }
}