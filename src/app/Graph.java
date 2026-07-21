package app;

import java.util.*;

public class Graph {
    // We use a Map, where the key is a vertex and the value is a set of adjacent vertices
    private final Map<Integer, Set<Integer>> adjacencyList;

    // Class constructor
    public Graph() {
        this.adjacencyList = new HashMap<>();
    }

    // Vertex addition method
    public void addVertex(int vertex) {
        if (!adjacencyList.containsKey(vertex)) {
            adjacencyList.put(vertex, new HashSet<>());
            System.out.println("Вершину " + vertex + " додано.");
        } else {
            System.out.println("Вершина " + vertex + " вже існує.");
        }
    }

    // Edge addition method (for undirected graph)
    public void addEdge(int source, int destination) {
        // If the vertices are not in the graph, we first add them
        if (!hasVertex(source)) addVertex(source);
        if (!hasVertex(destination)) addVertex(destination);

        adjacencyList.get(source).add(destination);
        adjacencyList.get(destination).add(source); // Two-way communication
        System.out.println("Ребро між " + source + " та " + destination + " додано.");
    }

    // Method for deleting a vertex and all its links
    public void removeVertex(int vertex) {
        if (!hasVertex(vertex)) {
            System.out.println("Вершину " + vertex + " не знайдено для видалення.");
            return;
        }
        // We remove references to this vertex from adjacent vertices
        for (int adjacent : adjacencyList.get(vertex)) {
            adjacencyList.get(adjacent).remove(vertex);
        }
        // Removing the vertex itself from the map
        adjacencyList.remove(vertex);
        System.out.println("Вершину " + vertex + " та всі її ребра видалено.");
    }

    // Rib removal method
    public void removeEdge(int source, int destination) {
        if (hasEdge(source, destination)) {
            adjacencyList.get(source).remove(destination);
            adjacencyList.get(destination).remove(source);
            System.out.println("Ребро між " + source + " та " + destination + " видалено.");
        } else {
            System.out.println("Ребро між " + source + " та " + destination + " не існує.");
        }
    }

    // Method for checking the existence of a vertex
    public boolean hasVertex(int vertex) {
        return adjacencyList.containsKey(vertex);
    }

    // Method for checking the existence of an edge
    public boolean hasEdge(int source, int destination) {
        return hasVertex(source) && adjacencyList.get(source).contains(destination);
    }

    // Additional method for outputting the graph to the console
    public void printGraph() {
        System.out.println("\n--- Поточний стан графу ---");
        if (adjacencyList.isEmpty()) {
            System.out.println("Граф порожній.");
            return;
        }
        for (Map.Entry<Integer, Set<Integer>> entry : adjacencyList.entrySet()) {
            System.out.println("Вершина " + entry.getKey() + " з'єднана з: " + entry.getValue());
        }
        System.out.println("---------------------------\n");
    }
}