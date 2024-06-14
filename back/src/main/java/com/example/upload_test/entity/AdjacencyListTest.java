package com.example.upload_test.entity;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class AdjacencyListTest {
    Map<String, Vertex> vertices; // 顶点集合
    Map<Vertex,List<Vertex>> graph = new LinkedHashMap<>(); // 由给定顶点和它们的邻接顶点连接形成的图
    List<Path> pathList = new ArrayList<>(); // 路径集合
    List<Path> childPathList = new ArrayList<>(); // 子路径集合
    String startName = ""; // 路径开始节点的名称
    String endName = ""; // 路径结束节点的名称
    boolean pathflag = false;
    int count = 0;
    //    创建一个用于存储所有路径的子路信息
    Map<String, List<Path>> childPathMap = new LinkedHashMap<>();

    public AdjacencyListTest() {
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

    // 使用BFS和回溯查找所有路径
    public List<List<String>> findAllPaths(Vertex start, Vertex end) {
//        此集合用来存储所有的路径
        List<List<String>> allPaths = new ArrayList<>();
//        判断开始节点和结束节点在路径中是否存在
        if (start == null || end == null) return allPaths;

        // 使用HashSet存储已访问的顶点，避免环路
//        Set<Vertex> visited = new HashSet<>();

//        设置一个visitedlist用于存储所有已访问的节点
        Set<Vertex> visitedList = new HashSet<>();

        // 使用LinkedList存储当前路径的顶点
        LinkedList<Vertex> currentPath = new LinkedList<>();
        currentPath.add(start);

        // 使用队列存储待处理的路径
        Queue<LinkedList<Vertex>> queue = new LinkedList<>();
        queue.offer(currentPath);

        // 当队列不为空时，循环继续
        // 队列中存储的是当前正在遍历的路径，这些路径是LinkedList的实例，包含从起始顶点到当前顶点的所有顶点
        while (!queue.isEmpty()) {
            // 从队列中取出一个路径（LinkedList），并将其引用赋值给currentPath
            // poll()方法会移除并返回队列的头部元素
            currentPath = queue.poll();

            // 获取当前路径上的最后一个顶点，即当前正在处理的顶点
            Vertex lastVertex = currentPath.getLast();

            // 如果到达目标顶点，则添加当前路径到结果中(判断当前路径的最后一个顶点是否是目标顶点end,如果是，那么说明找到了一条从起始顶点到目标顶点的完整路径)
            if (lastVertex.equals(end)) {
                List<String> path = new ArrayList<>();
                // 遍历当前路径上的所有顶点
                for (Vertex v : currentPath) {
                    // 将每个顶点的名称添加到path列表中
                    path.add(v.getVertexName());
                }
                // 将找到的路径（以顶点名称列表的形式）添加到结果集合allPaths中
                allPaths.add(path);
            } else {
                Set<Vertex> visited = new HashSet<>(currentPath); // 使用当前路径作为已访问节点的集合
                visitedList.addAll(visited);
                // 否则，遍历当前顶点的所有未访问的邻接顶点
                for (Vertex neighbor : lastVertex.connections) {
//                    if (!visitedList.contains(neighbor) && lastVertex.getLayer() < neighbor.getLayer()) {
                    if (!visitedList.contains(neighbor)) {
                        // 复制当前路径并添加新的邻接顶点
                        LinkedList<Vertex> newPath = new LinkedList<>(currentPath);
                        newPath.add(neighbor);
                        // 标记新顶点为已访问（注意：这里我们仅在当前路径的上下文中标记为已访问）
                        visited.add(neighbor);
                        // 将新路径加入队列
                        queue.offer(newPath);
                    }
                }

                // 移除当前路径的最后一个顶点，以便进行回溯
//                visited.remove(lastVertex);
            }
        }

        return allPaths;
    }

    // 调用时，需要初始化path和visited为空列表和集合，levelSet也为空集合
    public List<List<String>> findAndPrintAllPathsBFS(String start, String end) {
//        List<Vertex> path = new ArrayList<>();
//        Set<Vertex> visited = new HashSet<>();
//        Set<Vertex> levelSet = new LinkedHashSet<>(); // 使用LinkedHashSet保持插入顺序
        Vertex startVertex = getVertex(start);
        Vertex endVertex = getVertex(end);
//        List<List<String>> allPaths = findAllPaths(startVertex, endVertex);
        return findAllPaths(startVertex, endVertex);
    }

    // 调用时，需要初始化path和visited为空列表和集合，levelSet也为空集合
    public void findAndPrintAllPathsDFS(String start, String end) {
        List<Vertex> path = new ArrayList<>();
        Set<Vertex> visited = new HashSet<>();
        Set<Vertex> levelSet = new LinkedHashSet<>(); // 使用LinkedHashSet保持插入顺序
        findAllPaths(start, end, path, visited);
//        return findAllPaths(startVertex, endVertex);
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
                graph.put(vertex, vertex.connections);
            }
        }
    }


    public List<Vertex> printGraph1() {
        System.out.println();
        Map<String, Vertex> sortedMap = new TreeMap<>(vertices);
        for (Vertex vertex : sortedMap.values()) {
            if("0_0".equals(vertex.getVertexName())){
                vertex.setLayer(1);
            }
            List<Vertex> connections = vertex.getConnections();
//            for (Vertex v : connections) {
//                if (v.getLayer() == null){
//                    v.setLayer(vertex.getLayer()+1);
//                }
//            }
            if(vertex.connections.size() != 0){
                System.out.println(vertex + " connections: " + vertex.connections);
            }
        }

        //        ***************************************************************************************
//        用于输出 节点 的csv文件
//        List<String> nodes = new ArrayList<>();
//        for (Vertex vertex : vertices.values()) {
//            nodes.add(vertex.getVertexName());
//        }
//        String csvFile = "D:\\node11.csv"; // 输出CSV文件的路径和名称
//        try (BufferedWriter writer = new BufferedWriter(new FileWriter(csvFile))) {
//            for (String line : nodes) {
//                writer.write(line);
//                writer.newLine(); // 添加换行符以开始新行
//            }
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//        System.out.println("节点的CSV文件已成功创建！");
//        ***************************************************************************************

//        ***************************************************************************************
//        用于输出 边 的csv文件
//        String csvFile1 = "D:\\edge11.csv"; // 输出CSV文件的路径和名称
//        try (BufferedWriter writer = new BufferedWriter(new FileWriter(csvFile1))) {
//            // 遍历所有的顶点
//            for (Vertex vertex : vertices.values()) {
//                if (!vertex.connections.isEmpty()) {
//                    // 遍历顶点的每一个连接
//                    for (Vertex connection : vertex.connections) {
//                        // 写入CSV行，格式为：源顶点名, 连接顶点名
//                        writer.write(vertex.getVertexName() + "," + connection.getVertexName());
//                        writer.newLine(); // 添加换行符以开始新行
//                    }
//                }
//            }
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//
//        System.out.println("边的CSV文件已成功创建！");
//        ***************************************************************************************

        List<Vertex> vertexList = new ArrayList<>(vertices.values());
        return vertexList;
    }
    // DFS方法来查找并打印所有路径
    public void findAllPaths(String start, String end, List<Vertex> path, Set<Vertex> visited) {
        Vertex currentVertex = getVertex(start);
        if (currentVertex == null) {
            return;
        }

        // 检查当前顶点是否已经在路径中
        if (path.contains(currentVertex)) {
            return; // 如果在路径中，则跳过以避免环路
        }

        path.add(currentVertex); // 将当前顶点添加到路径中
        visited.add(currentVertex); // 标记当前顶点为已访问

        // 如果当前顶点就是目标顶点，则打印路径
        if (currentVertex.getVertexName().equals(end)) {
            printPath(path);
        } else {
            // 否则，递归遍历当前顶点的所有邻接顶点
            for (Vertex neighbor : currentVertex.getConnections()) {
                if (!visited.contains(neighbor)) {
                    findAllPaths(neighbor.getVertexName(), end, path, visited);
                }
            }
        }
        // 回溯，移除当前顶点，以便尝试其他路径
        path.remove(path.size() - 1);
        visited.remove(currentVertex);
    }

    // 打印路径的辅助方法
    private void printPath(List<Vertex> path) {
        count++;
        System.out.print("索引："+count+" Path: ");

        for (int i = 0; i < path.size(); i++) {
            System.out.print(path.get(i).getVertexName()+" ");
        }
        System.out.println();
    }

    // 调用findAllPaths，并初始化路径和访问集合
    public List<Path> findAllPaths(String start, String end, boolean flag) {
        pathflag = flag;
        startName = start;
        endName = end;
        List<Vertex> path = new ArrayList<>();
        Set<Vertex> visited = new HashSet<>();
        findAllPaths(start, end, path, visited);

        return pathList;
    }

    // 辅助方法：打印路径
    private void printPath1(List<Vertex> path) {
        count++;
        System.out.print("索引："+count+" Path: ");

        for (int i = 0; i < path.size(); i++) {
            System.out.print(path.get(i).getVertexName()+" ");
        }
        System.out.println();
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
