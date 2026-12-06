package demos;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;

class Graph {
	int noOfVertices;
	List<List<Integer>> adjanceylist;

	public Graph(int noOfVertices) {
		this.noOfVertices = noOfVertices;
		adjanceylist = new ArrayList<>();

		for (int i = 0; i < noOfVertices; i++) {
			adjanceylist.add(new ArrayList<Integer>());
		}
	}

	public void addEdge(int x, int y) {
		adjanceylist.get(x).add(y);
		adjanceylist.get(y).add(x);
	}

	public void dfs(int startvertex) {
		System.out.println("Traversing graph in dfs............\n");

		boolean visited[] = new boolean[noOfVertices];
		dfs(startvertex, visited);
	}

	private void dfs(int vertex, boolean visited[]) {
		visited[vertex] = true;
		System.out.print(vertex + " ");

		for (int neighbour : adjanceylist.get(vertex)) {
			if (!visited[neighbour]) {
				dfs(neighbour, visited);
			}
		}
	}

	public void dfsIterative(int startVertex) {
		Deque<Integer> stack = new ArrayDeque<Integer>();
		boolean visited[] = new boolean[noOfVertices];
		stack.push(startVertex);

		while (!stack.isEmpty()) {
			int vertex = stack.pop();
			if (!visited[vertex]) {
				visited[vertex] = true;
				System.out.print(vertex + " ");

				for (int i = adjanceylist.get(vertex).size() - 1; i >= 0; i--) {
					int neighbour = adjanceylist.get(vertex).get(i);
					if (!visited[neighbour]) {
						stack.push(neighbour);
					}
				}
			}
		}
		
	}
	
	public void bfs(int startVertex) {
		Deque<Integer> queue = new LinkedList<Integer>();
		boolean visited [] = new boolean [noOfVertices];
		
		queue.add(startVertex);
		
		visited[startVertex]= true;
		
		while(!queue.isEmpty()) {
			int vertex = queue.poll();
			System.out.print(vertex+ " ");
			
			for(int neighbour : adjanceylist.get(vertex)) {
				if(!visited[neighbour]) {
					visited[neighbour]= true;
					queue.add(neighbour);
				}
			}
		}
	}

	public void display() {
		for (int i = 0; i < noOfVertices; i++) {
			System.out.print(i + " -> ");
			List<Integer> innerList = adjanceylist.get(i);
			for (int ever : innerList) {
				System.out.print(ever + " ");
			}
			System.out.println();
		}
	}
	
	
}

public class GraphOperation {

	public static void main(String[] args) {
		Graph graph = new Graph(7);
		graph.addEdge(0, 1);
		graph.addEdge(0, 4);
		graph.addEdge(1, 2);
		graph.addEdge(2, 3);
		graph.addEdge(3, 4);
		graph.addEdge(4, 5);
		graph.addEdge(5, 6);

		graph.display();

		System.out.println("The DFS is displaying the recursion \n");

		graph.dfs(0);

		System.out.println();
		System.out.println("The Dfs Iteretive display\n");
		graph.dfsIterative(0);
		
		System.out.println("\nThe Display the bfs using Queue. \n");
		graph.bfs(0);

	}

}
