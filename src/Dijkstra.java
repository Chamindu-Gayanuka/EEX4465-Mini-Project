import java.util.*;

public class Dijkstra {
    public static int findShortestPath(Map<String, List<Graph.Edge>> graph, String start, String end) {
        Map<String, Integer> distances = new HashMap<>();
        PriorityQueue<Node> priorityQueue = new PriorityQueue<>(Comparator.comparingInt(n -> n.dist));
        priorityQueue.add(new Node(start, 0));
        distances.put(start, 0);

        while (!priorityQueue.isEmpty()) {
            Node current = priorityQueue.poll();

            if (current.name.equals(end)) return current.dist;

            for (Graph.Edge edge : graph.getOrDefault(current.name, new ArrayList<>())) {
                int newDist = current.dist + edge.weight;
                if (newDist < distances.getOrDefault(edge.target, Integer.MAX_VALUE)) {
                    distances.put(edge.target, newDist);
                    priorityQueue.add(new Node(edge.target, newDist));
                }
            }
        }
        return -1; // unreachable
    }

    static class Node {
        String name;
        int dist;

        Node(String name, int dist) {
            this.name = name;
            this.dist = dist;
        }
    }
}
