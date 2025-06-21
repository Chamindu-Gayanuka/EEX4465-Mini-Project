import java.util.*;

public class Graph {
    private Map<String, List<Edge>> adjacencyList = new HashMap<>();

    // Add an edge between two nodes
    public void addEdge(String from, String to, int distance) {
        adjacencyList.putIfAbsent(from, new ArrayList<>());
        adjacencyList.putIfAbsent(to, new ArrayList<>());
        adjacencyList.get(from).add(new Edge(to, distance));
        adjacencyList.get(to).add(new Edge(from, distance)); // For undirected graph
    }

    // Find the shortest distance between two nodes
    public int getShortestDistance(String start, String end) {
        return Dijkstra.findShortestPath(adjacencyList, start, end);
    }

    static class Edge {
        String target;
        int weight;

        Edge(String target, int weight) {
            this.target = target;
            this.weight = weight;
        }
    }
}
