package com.example.upload_test.entity;

import java.util.*;

public class AdjacencyList1 {
    Map<String, Vertex> vertices; // 顶点集合
    List<Path> pathList = new ArrayList<>(); // 路径集合
    int count = 0;

    public AdjacencyList1() {
        this.vertices = new HashMap<>();
    }

    public Vertex getVertex(String name) {
        return vertices.get(name);
    }

    public void addVertex(String name) {
        if (!vertices.containsKey(name)) {
            vertices.put(name, new Vertex(name));
        }
    }

    public void addVertex1(String name, String type, String nodePoint) {
        if (!vertices.containsKey(name)) {
            vertices.put(name, new Vertex(name, type, nodePoint));
        }
    }

    public void addEdge(String from, String to) {
        Vertex fromVertex = getVertex(from);

        Vertex toVertex = getVertex(to);

        fromVertex.addConnection(toVertex);
        // 如果是无向图，这里还需要添加从to到from的连接
        if(toVertex!=null){
            toVertex.addConnection(fromVertex);
        }
    }

    public void printGraph() {
        System.out.println();
        for (Vertex vertex : vertices.values()) {
            if(vertex.connections.size() != 0){
                System.out.println(vertex + " connections: " + vertex.connections);
            }
        }
    }


    public List<Vertex> printGraph1() {
        System.out.println();
        for (Vertex vertex : vertices.values()) {
            if(vertex.connections.size() != 0){
                System.out.println(vertex + " connections: " + vertex.connections);
            }
        }
        List<Vertex> vertexList = new ArrayList<>(vertices.values());
        return vertexList;
    }

    // 辅助方法：使用DFS查找从start到end的所有路径
    public static List<List<Vertex>> findAllPaths(Vertex start, Vertex end, Set<Vertex> visited) {
        List<List<Vertex>> paths = new ArrayList<>();
        List<Vertex> currentPath = new ArrayList<>();
        currentPath.add(start);

        if (start.equals(end)) {
            paths.add(new ArrayList<>(currentPath));
            return paths;
        }

        visited.add(start);

        for (Vertex neighbor : start.getConnections()) {
            if (!visited.contains(neighbor)) {
                currentPath.add(neighbor);
                paths.addAll(findAllPaths(neighbor, end, visited));
                currentPath.remove(currentPath.size() - 1); // 回溯
            }
        }

        visited.remove(start); // 回溯

        return paths;
    }

    // 查找从start到图中所有其他顶点的所有路径
    public static Map<Vertex, List<List<Vertex>>> findAllPathsFrom(Vertex start) {
        Map<Vertex, List<List<Vertex>>> allPaths = new HashMap<>();

        for (Vertex vertex : getAllVertices(start)) {
            if (!vertex.equals(start)) {
                Set<Vertex> visited = new HashSet<>();
                allPaths.put(vertex, findAllPaths(start, vertex, visited));
            }
        }

        return allPaths;
    }

    // 获取图中所有顶点的集合（辅助方法）
    private static Set<Vertex> getAllVertices(Vertex start) {
        Set<Vertex> vertices = new HashSet<>();
        Queue<Vertex> queue = new LinkedList<>();
        queue.add(start);

        while (!queue.isEmpty()) {
            Vertex current = queue.poll();
            vertices.add(current);

            for (Vertex neighbor : current.getConnections()) {
                if (!vertices.contains(neighbor)) {
                    queue.add(neighbor);
                }
            }
        }

        return vertices;
    }

    // 生成给定路径的所有子路径
    public static List<List<Vertex>> generateSubpaths(List<Vertex> path) {
        List<List<Vertex>> subpaths = new ArrayList<>();

        for (int i = 0; i < path.size(); i++) {
            for (int j = i + 1; j <= path.size(); j++) {
                subpaths.add(new ArrayList<>(path.subList(i, j)));
            }
        }

        return subpaths;
    }

    public Map<String, Vertex> getVertices(){
        return vertices;
    }

    public double getDistance(String nodePoint1, String nodePoint2) {
        String[] pointArr1 = nodePoint1.split(";");
        Integer x1 = Integer.parseInt(pointArr1[0]);
        Integer y1 = Integer.parseInt(pointArr1[1]);
        Integer z1 = Integer.parseInt(pointArr1[2]);

        String[] pointArr2 = nodePoint2.split(";");
        Integer x2 = Integer.parseInt(pointArr2[0]);
        Integer y2 = Integer.parseInt(pointArr2[1]);
        Integer z2 = Integer.parseInt(pointArr2[2]);
        double distance = Math.sqrt(
                Math.pow((x2-x1),2) +
                Math.pow((y2-y1),2) +
                Math.pow((z2-z1),2)
        );

        return distance;
    }
}
