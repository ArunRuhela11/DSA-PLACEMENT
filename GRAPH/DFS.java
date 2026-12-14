// package GRAPH;

import java.util.ArrayList;

public class DFS {
    static  void dfs(int node , ArrayList<ArrayList<Integer>> adj, boolean[] visited){
        visited[node] = true;

        System.out.print(node+ " ");

        for(int neighbour: adj.get(node)){
            if(!visited[neighbour]){

                dfs(neighbour, adj, visited);
            }
        }
    }
    public static void main(String[] args) {
        
        int V=5;

        ArrayList<ArrayList<Integer>> adj= new ArrayList<>();
        
        for (int i=0;i<V;i++){
            adj.add(new ArrayList<>());
        }    

        adj.get(0).add(1);
        adj.get(1).add(0);

        adj.get(0).add(2);
        adj.get(2).add(0);

        adj.get(1).add(2);
        adj.get(3).add(1);

        adj.get(2).add(4);
        adj.get(4).add(2);

        boolean[] visited= new boolean[V];
        dfs(0, adj, visited);

    }
    
}
