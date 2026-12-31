class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length;
        if(n==0) return 0;
        Map<Integer,Integer> map = new HashMap<>();
        for(int[] a : edges){
            int u = a[0];
            int v = a[1];
            map.put(u,map.getOrDefault(u,0)+1);
            map.put(v,map.getOrDefault(v,0)+1);
        }
        for(Map.Entry<Integer,Integer> e : map.entrySet()){
            if(e.getValue() == map.size()-1) return e.getKey();
        }
        return 0;
    }
}