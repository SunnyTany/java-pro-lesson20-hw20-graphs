package app;

public class Main {
    public static void main(String[] args) {
        Graph graph = new Graph();

        System.out.println("=== 1. ДОДАВАННЯ ВЕРШИН ТА РЕБЕР ===");
        graph.addVertex(1);
        graph.addVertex(2);
        graph.addEdge(1, 2);
        graph.addEdge(2, 3);
        graph.addVertex(4);

        graph.printGraph();

        System.out.println("=== 2. ПЕРЕВІРКА НАЯВНОСТІ ===");
        System.out.println("Чи є вершина 3? -> " + graph.hasVertex(3));
        System.out.println("Чи є вершина 5? -> " + graph.hasVertex(5));
        System.out.println("Чи є ребро 1-2? -> " + graph.hasEdge(1, 2));
        System.out.println("Чи є ребро 1-4? -> " + graph.hasEdge(1, 4));
        System.out.println();

        System.out.println("=== 3. ВИДАЛЕННЯ РЕБРА ===");
        graph.removeEdge(1, 2);
        System.out.println("Перевірка ребра 1-2 після видалення: " + graph.hasEdge(1, 2));
        graph.printGraph();

        System.out.println("=== 4. ВИДАЛЕННЯ ВЕРШИНИ ===");
        graph.removeVertex(3);
        graph.printGraph();

        System.out.println("Чи існує тепер вершина 3? -> " + graph.hasVertex(3));
    }
}