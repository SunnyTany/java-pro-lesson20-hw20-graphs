package app;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class Graph {
    // Оптимізовано: використовуємо конкретні класи для уникнення dynamic dispatch
    private final HashMap<Integer, HashSet<Integer>> adjacencyList;

    public Graph() {
        this.adjacencyList = new HashMap<>();
    }

    // а. Метод додавання вершини з перевикористанням hasVertex()
    public void addVertex(int vertex) {
        if (!hasVertex(vertex)) {
            adjacencyList.put(vertex, new HashSet<>());
            System.out.println("Вершину " + vertex + " додано.");
        } else {
            System.out.println("Вершина " + vertex + " вже існує.");
        }
    }

    // b. Метод додавання ребра
    public void addEdge(int source, int destination) {
        if (!hasVertex(source)) addVertex(source);
        if (!hasVertex(destination)) addVertex(destination);

        adjacencyList.get(source).add(destination);
        adjacencyList.get(destination).add(source);
        System.out.println("Ребро між " + source + " та " + destination + " додано.");
    }

    // c. Метод видалення вершини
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

    // d. Метод видалення ребра
    public void removeEdge(int source, int destination) {
        if (hasEdge(source, destination)) {
            adjacencyList.get(source).remove(destination);
            adjacencyList.get(destination).remove(source);
            System.out.println("Ребро між " + source + " та " + destination + " видалено.");
        } else {
            System.out.println("Ребро між " + source + " та " + destination + " не існує.");
        }
    }

    // e. Метод перевірки існування вершини
    public boolean hasVertex(int vertex) {
        return adjacencyList.containsKey(vertex);
    }

    // f. Метод перевірки існування ребра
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