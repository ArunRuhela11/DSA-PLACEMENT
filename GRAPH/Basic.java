// package GRAPH;

public class Basic {

    public static void main(String[] args) {

        int V=5;

        int[][] matrix= new int[V][V];
        
        int[][] edges= { {0,1},{0,3}, {1,4},{3,4},{4,2}};
    

      for(int i=0;i<edges.length;i++){

        int u= edges[i][0];
        int v= edges[i][1];

        matrix[u][v]= 1;
        matrix[v][u]=1;
        
          
    }

    for(int i=0;i<V;i++){
 
        for(int j=0;j<V;j++){

            System.out.print(matrix[i][j]+ " ");
        }
        System.out.println();
    }

}

    
}
