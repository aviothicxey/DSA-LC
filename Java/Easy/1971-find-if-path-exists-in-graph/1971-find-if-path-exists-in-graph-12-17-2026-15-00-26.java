class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0 ; i< n ;i++){
            adj.add(new ArrayList<>());
        }
        for(int i = 0 ; i < edges.length ;i++){
            int u = edges[i][0];
            int v = edges[i][1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        int[] vis = new int[n];
        vis[source] = 1;
        return dfs(source , destination , vis , adj);
    }
    boolean dfs(int curr, int dest, int[] vis ,ArrayList<ArrayList<Integer>> adj ){
        if(curr == dest){
            return true;
        }
        vis[curr] = 1;
        for(int i : adj.get(curr)){
            if(vis[i] != 1){
                if(dfs(i,dest,vis,adj))return true;
            }
        }
        return false;
    }
}