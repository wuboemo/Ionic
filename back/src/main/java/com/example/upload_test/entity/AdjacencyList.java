package com.example.upload_test.entity;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class AdjacencyList {
    Map<String, Vertex> vertices; // 顶点集合
    List<Path> pathList = new ArrayList<>(); // 路径集合
    List<Path> childPathList = new ArrayList<>(); // 子路径集合
    String startName = ""; // 路径开始节点的名称
    String endName = ""; // 路径结束节点的名称
    boolean pathflag = false;
    int count = 0;
    //    创建一个用于存储所有路径的子路信息
    Map<String, List<Path>> childPathMap = new LinkedHashMap<>();

    public AdjacencyList() {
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

        if(fromVertex!=null){
            fromVertex.addConnection(toVertex);
        }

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

//        ***************************************************************************************
//        用于输出 节点 的csv文件
//        List<String> nodes = new ArrayList<>();
//        for (Vertex vertex : vertices.values()) {
//            nodes.add(vertex.getVertexName());
//        }
//        String csvFile = "D:\\node.csv"; // 输出CSV文件的路径和名称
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
//        String csvFile1 = "D:\\edge.csv"; // 输出CSV文件的路径和名称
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

//        if(!"ELBO".equals(currentVertex.getType()) && !"CROS".equals(currentVertex.getType())){
//            path.add(currentVertex); // 将当前顶点添加到路径中
//            visited.add(currentVertex); // 标记当前顶点为已访问
//        }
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

//    public void findAllPaths(String start, String end, List<Vertex> path, Set<Vertex> visited) {
//        Vertex currentVertex = getVertex(start);
//
//        if (currentVertex == null) {
//            return;
//        }
//
//        // 标记当前顶点为已访问，无论其类型如何
//        visited.add(currentVertex);
//
//        // 检查当前顶点是否就是目标顶点
//        if (currentVertex.getVertexName().equals(end)) {
//            printPath(path);
//            return; // 如果找到目标顶点，直接返回，不再继续递归
//        }
//
//        // 如果当前顶点的类型不是ELBO或BEND，则将其添加到路径中
//        if (!"ELBO".equals(currentVertex.getType()) && !"BEND".equals(currentVertex.getType()) && !"ATTA-EMBE".equals(currentVertex.getType())) {
//            path.add(currentVertex);
//        }
//
//        // 递归遍历当前顶点的所有邻接顶点
//        for (Vertex neighbor : currentVertex.getConnections()) {
//            if (!visited.contains(neighbor)) {
//                // 递归调用，将当前路径和已访问集合传递下去
//                findAllPaths(neighbor.getVertexName(), end, path, visited);
//            }
//        }
//
//        // 回溯，移除当前顶点（仅当它不是ELBO或BEND时）
//        if (!"ELBO".equals(currentVertex.getType()) && !"BEND".equals(currentVertex.getType()) && !"ATTA-EMBE".equals(currentVertex.getType())) {
//            path.remove(path.size() - 1);
//        }
//    }

    // 打印路径的辅助方法
    private void printPath(List<Vertex> path) {
        List<Double> distances = new ArrayList<>();
        List<String> nodeList = new ArrayList<>(); // 用于存储顶点的集合
        Path path1 = new Path();

        count++;
        System.out.print("索引："+count+" Path: ");
        // 如果第一个元件的类型等于ELBO或ATTA或ATTA-EMBE或BRAN，将第一个元件的名称添加到最后 因为如果元件类型等于四种类型中的一种，那么元件就会在循环过程中被过滤掉
        if( "ATTA".equals(path.get(0).getType()) || "ATTA-EMBE".equals(path.get(0).getType()) || "BRAN".equals(path.get(0).getType()) || "BEND".equals(path.get(0).getType())){
            nodeList.add(path.get(0).getVertexName());
            System.out.print(path.get(0).getVertexName() + " ");
        }

        for (int i = 0; i < path.size(); i++) {
            if ( "ATTA".equals(path.get(i).getType()) || ("EQUI".equals(path.get(i).getType()) && path.get(i).getVertexName().contains("S")) || "TEXT".equals(path.get(i).getType())){
                continue;
            }
//            System.out.print(path.get(i).getVertexName()+" ");
//            解决埋管上桥架时输出过多无效的ATTA-EMBE类型的节点
            if(i>=1 && i <path.size()-1 && !(path.get(i-1).getType().equals("ATTA-EMBE") && path.get(i+1).getType().equals("ATTA-EMBE"))){
                // 当前顶点的前一个和后一个顶点类型不是都为"ATTA-EMBE"
                nodeList.add(path.get(i).getVertexName());
                System.out.print(path.get(i).getVertexName()+" ");
            }

            Vertex v1 = path.get(i);
            int index = 0;
            // 这个判断用于解决最后一个元素获取下一个元素时的下标越界异常
            if(i+1 > path.size()-1){
                continue;
            }
//            用于判断下一个不是ELBO或ATTA或BRAN的位置
            if( "ATTA".equals(path.get(i+1).getType()) || "BRAN".equals(path.get(i+1).getType())){
                for (int j = i+1; j < path.size(); j++) {
                    if( "ATTA".equals(path.get(j).getType()) && "BRAN".equals(path.get(j).getType())){
                        index = j;
                    }
                }
            } else {
                index = i+1;
            }
//            Vertex v2 = path.get(index);
//            String p1 = v1.getNodePoint();
//            String p2 = v2.getNodePoint();
//            distances.add(getDistance(p1,p2));
//            if(!"".equals(p1) && !"".equals(p2) && p1!=null && p2!=null){
//                distances.add(getDistance(p1,p2));
//            }
        }
        // 如果最后一个元件的类型等于ELBO或ATTA或ATTA-EMBE或BRAN，将最后一个元件的名称添加到最后 因为如果元件类型等于四种类型中的一种，那么元件就会在循环过程中被过滤掉
        if( "ATTA-EMBE".equals(path.get(path.size()-1).getType()) || "ATTA".equals(path.get(path.size()-1).getType()) || "BRAN".equals(path.get(path.size()-1).getType()) || "BEND".equals(path.get(path.size()-1).getType())){
            nodeList.add(path.get(path.size()-1).getVertexName());
            System.out.print(path.get(path.size()-1).getVertexName() + " ");
        }

        System.out.println();

        path1.setNodeList(nodeList);
        String countStr = String.format("%04d", count);
        path1.setId(startName+"_"+endName+"_"+countStr);
//        path1.setDistance();

        double pathLength = 0;
        for (int i = 0; i < distances.size(); i++) {
            pathLength += distances.get(i);
        }

        path1.setDistance(pathLength);
        path1.setRandomUUID(UUID.randomUUID().toString().toUpperCase());

//        for (List<String> subPath : findSubPaths(nodeList)) {
//            if (subPath.size()<2) {
//                continue;
//            }
//            Path path2 = new Path();
//            path2.setNodeList(subPath);
//
////            System.out.println(subPath);
//            childPathList.add(path2);
//        }
//
//        childPathMap.put(startName+" "+endName,childPathList);
//        System.out.println("子路径："+childPathMap.toString());

//        generateSubPaths(nodeList);

        pathList.add(path1);
        String filePath = "D:\\output.txt";
        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(
                        new FileOutputStream(filePath),
                        StandardCharsets.UTF_8))) {
            for (Path path2 : pathList) {
                writer.write(path2.toString());
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

//        System.out.println("路径长度：" + pathLength);
    }

    // 调用findAllPaths，并初始化路径和访问集合
    public List<Path> findAllPaths(String start, String end, boolean flag) {
        pathflag = flag;
        startName = start;
        endName = end;
        List<Vertex> path = new ArrayList<>();
        Set<Vertex> visited = new HashSet<>();
        findAllPaths(start, end, path, visited);

//        Collections.sort(pathList, (a,b)->{
//            return (int) (b.getDistance() - a.getDistance());
//        });
//        if(pathList!=null){
//            System.out.println("pathList:"+pathList.toString());
//        }
        return pathList;
    }

    // 生成给定路径的所有子路径（包括原路径）
//    public static List<List<String>> generateSubPaths(List<String> path) {
//        List<List<String>> subPaths = new ArrayList<>();
//        for (int i = 0; i <= path.size(); i++) {
//            subPaths.add(path.subList(0, i));
//        }
//        System.out.println("subPaths:"+subPaths.toString());
//        return subPaths;
//    }
//
//    public Map<String, Vertex> getVertices(){
//        return vertices;
//    }

    public List<List<String>> findSubPaths(List<String> path) {
        List<List<String>> subPaths = new ArrayList<>();

        // 遍历路径上的每个节点，作为子路径的起始点
        for (int i = 0; i < path.size(); i++) {
            // 从当前节点开始，逐个添加后续节点到子路径中
            List<String> currentSubPath = new ArrayList<>();
            for (int j = i; j < path.size(); j++) {
                currentSubPath.add(path.get(j));
                // 将子路径添加到结果列表中
                subPaths.add(new ArrayList<>(currentSubPath));
            }
        }

        return subPaths;
    }

    public double getDistance(String nodePoint1, String nodePoint2) {
        String[] pointArr1 = nodePoint1.split(";");
        Double x1 = Double.parseDouble(pointArr1[0]);
        Double y1 = Double.parseDouble(pointArr1[1]);
        Double z1 = Double.parseDouble(pointArr1[2]);

        String[] pointArr2 = nodePoint2.split(";");
        Double x2 = Double.parseDouble(pointArr2[0]);
        Double y2 = Double.parseDouble(pointArr2[1]);
        Double z2 = Double.parseDouble(pointArr2[2]);
        double distance = Math.sqrt(
                Math.pow((x2-x1),2) +
                Math.pow((y2-y1),2) +
                Math.pow((z2-z1),2)
        );

        return distance;
    }
}
