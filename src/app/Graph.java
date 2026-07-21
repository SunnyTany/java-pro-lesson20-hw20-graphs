package app;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class Graph {
    private final HashMap<Integer, HashSet<Integer>> adjacencyList;

    public Graph() {
        this.adjacencyList = new HashMap<>();
    }

    // Adding a vertex method with reuse of hasVertex()
    public void addVertex(int vertex) {
        if (!hasVertex(vertex)) {
            adjacencyList.put(vertex, new HashSet<>());
            System.out.println("Вершину " + vertex + " додано.");
        } else {
            System.out.println("Вершина " + vertex + " вже існує.");
        }
    }

    // Edge addition method
    public void addEdge(int source, int destination) {
        if (!hasVertex(source)) addVertex(source);
        if (!hasVertex(destination)) addVertex(destination);

        adjacencyList.get(source).add(destination);
        adjacencyList.get(destination).add(source);
        System.out.println("Ребро між " + source + " та " + destination + " додано.");
    }

    // Vertex deletion method
    public void removeVertex(int vertex) {
        if (!hasVertex(vertex)) {
            System.out.println("Вершину " + vertex + " не знайдено для видалення.");
            return;
        }
        for (int adjacent : adjacencyList.get(vertex)) {
            adjacencyList.get(adjacent).remove(vertex);
        }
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

    public void printGraph() {
        System.out.println("\n--- Поточний стан графу ---");
        if (adjacencyList.isEmpty()) {
            System.out.println("Граф порожній.");
            return;
        }
        for (Map.Entry<Integer, HashSet<Integer>> entry : adjacencyList.entrySet()) {
            System.out.println("Вершина " + entry.getKey() + " з'єднана з: " + entry.getValue());
        }
        System.out.println("---------------------------\n");
    }
}