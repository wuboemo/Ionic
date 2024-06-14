package com.example.upload_test.service.Impl;

import com.example.upload_test.entity.AdjacencyListTest;
import com.example.upload_test.entity.Path;
import com.example.upload_test.entity.Vertex;
import org.junit.Test;

import java.util.*;

public class GenerateAdjacencyList {
    // 用于存储路径的邻接表
    AdjacencyListTest adjacencyList = new AdjacencyListTest();

    //    创建一个用于存储所有路径信息的 Map
    Map<String, List<Path>> pathsMap = new LinkedHashMap<>();

    //    创建一个用于存储所有子路径信息的 Map
    Map<String, List<Path>> childPathsMap = new LinkedHashMap<>();

    @Test
    public void method1() {
//        定义有多少行数据
        int row = 6;
//        定义有多少列数据
        int col = 6;
        // 创建一个row x col的二维数组用于存储节点名称
        String[][] adjacencyTable = new String[row][col];
        // 用于存储 所有的顶点集合
        List<Vertex> vertices = new ArrayList<>();

        // 初始化10行
        for (int i = 0; i < row; i++) {
            // 初始化每行的20个节点名称
            for (int j = 0; j < col; j++) {
                // 节点名称格式为 "ii"，其中i是行索引（0-9），j是列索引（0-19），前面补零
                String nodeName = i + "_" + j;
                Vertex vertex = new Vertex(nodeName);
                vertices.add(vertex);
                adjacencyList.addVertex(nodeName);
                adjacencyTable[i][j] = nodeName;
            }
        }

        // 打印邻接表以验证
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.print(adjacencyTable[i][j] + " ");
            }
            System.out.println(); // 每行打印完后换行
        }

        System.out.println("***************************************************");

        //        用于构建邻接表

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.print(adjacencyTable[i][j] + " ");
                if (i == 0 && j == 0) { // 当点是左上角的点时
                    adjacencyList.addEdge(adjacencyTable[i][j], adjacencyTable[i][j + 1]);
                    adjacencyList.addEdge(adjacencyTable[i][j], adjacencyTable[i + 1][j]);
                } else if (i == 0 && j == col - 1) { // 当点是右上角的点时
                    adjacencyList.addEdge(adjacencyTable[i][j], adjacencyTable[i][j - 1]);
                    adjacencyList.addEdge(adjacencyTable[i][j], adjacencyTable[i + 1][j]);
                } else if (i == row - 1 && j == 0) { // 当点是左下角的点时
                    adjacencyList.addEdge(adjacencyTable[i][j], adjacencyTable[i - 1][j]);
                    adjacencyList.addEdge(adjacencyTable[i][j], adjacencyTable[i][j + 1]);
                } else if (i == row - 1 && j == col - 1) { // 当点是右下角的点时
                    adjacencyList.addEdge(adjacencyTable[i][j], adjacencyTable[i][j - 1]);
                    adjacencyList.addEdge(adjacencyTable[i][j], adjacencyTable[i - 1][j]);
                } else if (i == 0 && j > 0 && j < col - 1) { // 当点是第一行的数据且不是头尾数据时
                    adjacencyList.addEdge(adjacencyTable[i][j], adjacencyTable[i + 1][j]); // 连接下方数据
                    adjacencyList.addEdge(adjacencyTable[i][j], adjacencyTable[i][j - 1]); // 连接左边数据
                    adjacencyList.addEdge(adjacencyTable[i][j], adjacencyTable[i][j + 1]); // 连接右边数据
                } else if (i == row - 1 && j > 0 && j < col - 1) { // 当点是最后一行的数据且不是头尾数据时
                    adjacencyList.addEdge(adjacencyTable[i][j], adjacencyTable[i - 1][j]); // 连接上方数据
                    adjacencyList.addEdge(adjacencyTable[i][j], adjacencyTable[i][j - 1]); // 连接左边数据
                    adjacencyList.addEdge(adjacencyTable[i][j], adjacencyTable[i][j + 1]); // 连接右边数据
                } else if (j == 0 && i > 0 && i < row - 1) { // 当点是第一列的数据且不是头尾数据时
                    adjacencyList.addEdge(adjacencyTable[i][j], adjacencyTable[i][j + 1]); // 连接右边数据
                    adjacencyList.addEdge(adjacencyTable[i][j], adjacencyTable[i - 1][j]); // 连接上方数据
                    adjacencyList.addEdge(adjacencyTable[i][j], adjacencyTable[i + 1][j]); // 连接下边数据
                } else if (j == col - 1 && i > 0 && i < row - 1) { // 当点是最后一列的数据且不是头尾数据时
                    adjacencyList.addEdge(adjacencyTable[i][j], adjacencyTable[i][j - 1]); // 连接左边数据
                    adjacencyList.addEdge(adjacencyTable[i][j], adjacencyTable[i - 1][j]); // 连接上方数据
                    adjacencyList.addEdge(adjacencyTable[i][j], adjacencyTable[i + 1][j]); // 连接下边数据
                } else {
                    adjacencyList.addEdge(adjacencyTable[i][j], adjacencyTable[i - 1][j]);
                    adjacencyList.addEdge(adjacencyTable[i][j], adjacencyTable[i + 1][j]);
                    adjacencyList.addEdge(adjacencyTable[i][j], adjacencyTable[i][j - 1]);
                    adjacencyList.addEdge(adjacencyTable[i][j], adjacencyTable[i][j + 1]);
                }
            }
            System.out.println();
        }
        adjacencyList.printGraph1();
        //获得系统的时间，单位为毫秒
        long time1 = System.currentTimeMillis();
        String startNode = "0_0";
        String endNode = "1_0";
//        List<List<String>> AllPathsBFS = adjacencyList.findAndPrintAllPathsBFS(startNode, endNode);
        adjacencyList.findAndPrintAllPathsDFS(startNode, endNode);
        int index = 0;

        List<Path> pathList = new ArrayList<>();
//        for (List<String> allPathsBF : AllPathsBFS) {
//            index++;
//            System.out.print("索引:"+index+" Path: ");
//            for (String s : allPathsBF) {
//                System.out.print(s + " ");
//            }
//            System.out.println();
//
//            Path path = new Path();
//            path.setNodeList(allPathsBF);
//
////            设置一个随机ID
//            path.setRandomUUID(UUID.randomUUID().toString().toUpperCase());
//
//            pathList.add(path);
//
//            //            打印子集
//            List<List<String>> subsets = getAllPairs(allPathsBF);
//            path.setChildList(subsets);
//
//            for (List<String> subset : subsets) {
////                System.out.println(subset);
////                存储所有子路信息的List
//                List<Path> childPathList = new ArrayList<>();
////                获取所有子集的两点之间的所有路径
////                获取到起点
//                String childStartNode = subset.get(0);
////                获取到终点
//                String childEndNode = subset.get(1);
////                获取起点到终点的所有路径
//                List<List<String>> AllChildPaths = adjacencyList.findAndPrintAllPathsBFS(childStartNode, childEndNode);
//
//                for (List<String> allChildPath : AllChildPaths) {
//                    Path path1 = new Path();
//                    path1.setNodeList(allChildPath);
////                    System.out.println("*********"+allChildPath.toString());
//                    childPathList.add(path1);
//                }
//                String keyString = childStartNode+"~"+childEndNode;
//                childPathsMap.put(keyString,childPathList);
//            }
//        }
        pathsMap.put(startNode + "~" + endNode, pathList);
//        System.out.println("全部路径："+pathsMap.toString());
//        System.out.println("子的全部路径："+childPathsMap.toString());

//        adjacencyList.findAndPrintAllPathsBFS
        long time2 = System.currentTimeMillis();
        System.out.println("耗时：" + (time2 - time1));
    }

    public static List<List<String>> getAllPairs(List<String> set) {
        List<List<String>> pairs = new ArrayList<>();
        if (set == null || set.size() < 2) {
            return pairs;
        }

        String firstElement = set.get(0);
        String lastElement = set.get(set.size() - 1);

        // 遍历集合中的每个元素（除了最后一个）
        for (int i = 0; i < set.size() - 1; i++) {
            // 从当前元素的下一个元素开始与其配对
            for (int j = i + 1; j < set.size(); j++) {
                if (!(set.get(i).equals(firstElement) && set.get(j).equals(lastElement))) {
                    // 创建一个新的组合列表
                    List<String> pair = Arrays.asList(set.get(i), set.get(j));
                    // 将组合添加到结果列表中
                    pairs.add(pair);
                }
            }
        }
        return pairs;
    }
}
