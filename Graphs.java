package apnacollege;
import java.util.*;

public class Graphs {
	
	static class Edge{
		int src;
		int dest;
		
		public Edge(int src, int dest) {
			this.src=src;
			this.dest= dest;
		}
		
	}
	public static void createGraph(ArrayList<Edge> graph[]) {
		
		for(int i=0; i< graph.length; i++) {
			
			graph[i]= new ArrayList<>();
		}
		
		//graph[1].add(new Edge(1, 5));
		graph[1].add(new Edge(1, 9));
		
		graph[2].add(new Edge(2, 4));
		graph[2].add(new Edge(2, 5));
		
		graph[4].add(new Edge(4, 2));
		graph[4].add(new Edge(4, 5));
		
		//graph[5].add(new Edge(5, 1));
		graph[5].add(new Edge(5, 2));
		graph[5].add(new Edge(5, 4));
		graph[5].add(new Edge(5, 9));
		
		graph[9].add(new Edge(9, 1));
		graph[9].add(new Edge(9, 5));
		
		//graph[9].add(new Edge(9, 5));
	}
	
	public static boolean bfsUtil(ArrayList<Edge> graph[], boolean vis[], int src, int parent[]) {
		
		Queue<Integer> q= new LinkedList<>();
		
		parent[src]= src;
		q.add(src);
		
		while(!q.isEmpty()) {
			
			int curr= q.remove();
			
			System.out.println(curr);
			if(!vis[curr]) {
				vis[curr]= true;
				
			    for(int i=0; i< graph[curr].size(); i++) {
					
				    Edge e= graph[curr].get(i);
				    if(!vis[e.dest] ) {
					    q.add(e.dest);
					    
					    parent[curr]= e.dest;
					    curr= e.dest;
					    System.out.println("parent of e.dest:"+curr+" e.dest: "+e.dest );
				    }
				    else if(parent[curr]!= e.dest) {
				    	return true;
					    
				    }
			    }
		    }
	    }
	    return false;
	}
	//detect cycle for undirected graphs
	public static boolean bfs(ArrayList<Edge>[] graph, int src ) {
		
		boolean[] vis= new boolean[graph.length];
		int parent[]= new int[graph.length];
		
		for(int i=0;i< graph.length; i++) {
			if(!vis[i]) {
				
				if(bfsUtil(graph, vis, src, parent)) {
					return true;
				}
			}
			
		}
		return false;
	}
	
	public static void main(String[] args) {
		
		int V=10;
		ArrayList<Edge> []graph= new ArrayList[V];
		createGraph(graph);
		
		int src= 1;
		System.out.println(bfs(graph, src));
	}
}
