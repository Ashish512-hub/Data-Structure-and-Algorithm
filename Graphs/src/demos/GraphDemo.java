package demos;

import java.util.ArrayList;
import java.util.List;

class Graph1 {
	int noOfVertex;
	List<List<Integer>> adjecencyList;

	public Graph1(int noOfVertex) {
		this.noOfVertex = noOfVertex;
		adjecencyList = new ArrayList<>();

		for (int i = 0; i < noOfVertex; i++) {
			adjecencyList.add(new ArrayList<Integer>());
		}
	}

	public void addEdge(int x, int y) {
		adjecencyList.get(x).add(y);
		adjecencyList.get(y).add(x);

	}

	public void dfs(int startVertex) {
		System.out.println("Travesing the Graph..........");

		boolean[] visited = new boolean[noOfVertex];
		dfs(startVertex, visited);
	}

	private void dfs(int vertex, boolean[] visited) {
		visited[vertex] = true;
		System.out.print(" | " + vertex + " | " + " ");

		for (int neighbour : adjecencyList.get(vertex)) {
			if (!visited[neighbour]) {
				dfs(neighbour, visited);
			}
		}

	}

	public void display() {
		for (int i = 0; i < adjecencyList.size(); i++) {
			System.out.print(i + " ");

			List<Integer> innerList = adjecencyList.get(i);
			for (int ever : innerList) {
				System.out.print(" | " + ever + " | " + " ");
			}
			System.out.println();
		}
	}

}

public class GraphDemo {

	public static void main(String[] args) {
		Graph1 graph = new Graph1(6);
		graph.addEdge(0, 1);
		graph.addEdge(0, 4);
		graph.addEdge(1, 2);
		graph.addEdge(2, 3);
		graph.addEdge(3, 4);
		graph.addEdge(4, 5);

		graph.display();
	}

}
