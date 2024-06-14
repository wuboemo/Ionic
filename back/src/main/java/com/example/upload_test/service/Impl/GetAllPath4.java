package com.example.upload_test.service.Impl;

import com.example.upload_test.domain.Cable;
import com.example.upload_test.entity.AdjacencyList;
import com.example.upload_test.entity.AdjacencyList1;
import com.example.upload_test.entity.Point;
import com.example.upload_test.entity.Vertex;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Service
public class GetAllPath4 {
    private List<LinkedHashMap<String, String>> bridgeMap1;
    private List<String> componentList = new ArrayList<>();
    private List<String> nodeList = new ArrayList<>();
    private int numVertices;  // 顶点数量
    private List<LinkedHashMap<String,Object>> totalPath = new ArrayList<>(); // 用于存储所有路径的集合
    int cableTrayIndex = 0;
    int cableBuriedIndex = 0;
    int cableTrenchIndex = 0;
    int CablePipeIndex = 0;
    int CableShiftIndex = 0;

    // 用于存储路径的邻接表
    private AdjacencyList adjacencyList = new AdjacencyList();
    private AdjacencyList1 adjacencyList1 = new AdjacencyList1();

    public void getAllPath(List<LinkedHashMap<String, String>> bridgeMap, List<Cable> cableList){
        bridgeMap1 = bridgeMap;
        numVertices = bridgeMap1.size() - 10;// 所有元件数量
        for (int i = 0; i < bridgeMap1.size(); i++) {
            if ("key=Cable tray".equals(bridgeMap1.get(i).get("1"))){
                cableTrayIndex = i;
            } else if ("key=Cable buried pipe".equals(bridgeMap1.get(i).get("1"))){
                cableBuriedIndex = i;
            } else if ("key=Cable trench".equals(bridgeMap1.get(i).get("1"))){
                cableTrenchIndex = i;
            } else if ("key=Cable pipe".equals(bridgeMap1.get(i).get("1"))){
                CablePipeIndex = i;
            } else if ("key=Cable shift".equals(bridgeMap1.get(i).get("1"))){
                CableShiftIndex = i;
            }

//            将所有元件名称存储到邻接表的顶点集合中
            if("/".equals(bridgeMap1.get(i).get("1").substring(0,1))){
                adjacencyList.addVertex1(bridgeMap1.get(i).get("1"), bridgeMap1.get(i).get("2"), bridgeMap1.get(i).get("6"));
            }
        }

        buildAdjacencyList(bridgeMap1);
        buildBuriedPipeConnection(bridgeMap1);
        buildCableShiftConnection(bridgeMap1);
        // 获取所有的顶点信息
        List<Vertex> vertexList = adjacencyList.printGraph1();

//        处理CableList中的数据以及遍历数据
//        for (int i = 0; i < cableList.size(); i++) {
//            System.out.println("电缆清册数据："+cableList.get(i));
//            String fromKKS = cableList.get(i).getFrom();
//            String toKKS = cableList.get(i).getTo();
//            // 设置标志值，用于判断最终是否进行查找路径的操作
//            int flag1 = 0;
//            int flag2 = 0;
//            String cmpName1 = "";
//            String cmpName2 = "";
//            for (int j = 0; j < bridgeMap1.size(); j++) {
//                if (bridgeMap1.get(j).get("7") != null && fromKKS != null && bridgeMap1.get(j).get("7").contains(fromKKS)){
////                    String cmpName = bridgeMap1.get(j).get("1");
//                    cmpName1 = bridgeMap1.get(j).get("8"); // 尾点连接元件名称
////                    System.out.println("开始的组件名称：" + cmpName);
////                    System.out.println("开始的尾点连接的组件名称：" + tailConnectionName);
//                    // 使用Stream API来查找匹配的顶点
//                    String finalCmpName = cmpName1;
//                    List<Vertex> matchingVertices = vertexList.stream()
//                            .filter(vertex -> vertex.getVertexName().equals(finalCmpName)) // 过滤出名称匹配的顶点
//                            .collect(Collectors.toList()); // 收集到一个新的列表中
//                    // 检查是否找到了匹配的顶点
//                    if (!matchingVertices.isEmpty()) {
//                        flag1 = 1;
//                    } else {
//                        System.out.println("没有找到顶点: " + cmpName1 + ",导致不可查找路径");
//                    }
//                }
//
//
//            }
//
//            for (int j = 0; j < bridgeMap1.size(); j++) {
//                if (bridgeMap1.get(j).get("7") != null && toKKS != null && bridgeMap1.get(j).get("7").contains(toKKS)){
////                    String cmpName = bridgeMap1.get(j).get("1");
//                    cmpName2 = bridgeMap1.get(j).get("8"); // 尾点连接元件名称
//    //                    System.out.println("结束的组件名称："+cmpName);
//    //                    System.out.println("结束的尾点连接的组件名称："+tailConnectionName);
//                    String finalCmpName1 = cmpName2;
//                    List<Vertex> matchingVertices = vertexList.stream()
//                            .filter(vertex -> vertex.getVertexName().equals(finalCmpName1)) // 过滤出名称匹配的顶点
//                            .collect(Collectors.toList()); // 收集到一个新的列表中
//                    // 检查是否找到了匹配的顶点
//                    if (!matchingVertices.isEmpty()) {
//                        flag2 = 1;
//                    } else {
//                        System.out.println("没有找到顶点: " + cmpName2 + ",导致不可查找路径");
//                    }
//                }
//            }
//
//            if(flag1 == 1 && flag2 == 1){ // 表明元件的尾点连接均存在
//                long time1 = System.currentTimeMillis();
//                System.out.println("from节点名称："+cmpName1);
//                System.out.println("to节点名称："+cmpName2);
//                adjacencyList.findAllPaths(cmpName1,cmpName2);
//                long time2 = System.currentTimeMillis();
//                System.out.println("耗时："+(time2-time1));
//            }
//        }


        // 遍历
//
//        Map<String, Vertex> vertices = adjacencyList.getVertices();
//        for (Vertex vertex : vertices.values()) {
//            if("BRAN".equals(vertex.getType()) && vertex.getVertexName().contains("B")){
//                nodeList.add(vertex.getVertexName());
//            }
//        }
//
//        System.out.println("符合条件的节点数据: "+nodeList.toString());
//
//        for (int i = 0; i < nodeList.size(); i++) {
//            for (int j = 0; j < nodeList.size(); j++) {
//                if(nodeList.get(i).substring(0,9).equals(nodeList.get(j).substring(0,9))){
//                    continue;
//                }
//                if(i!=j){
//                    //获得系统的时间，单位为毫秒
//                    long time1 = System.currentTimeMillis();
//                    System.out.println("第一个节点："+nodeList.get(i));
//                    System.out.println("第二个节点："+nodeList.get(j));
//                    adjacencyList.findAllPaths(nodeList.get(i),nodeList.get(j));
//                    long time2 = System.currentTimeMillis();
//                    System.out.println("耗时："+(time2-time1));
//                }
//            }
//        }


        //获得系统的时间，单位为毫秒
        long time1 = System.currentTimeMillis();
        Optional<Vertex> foundVertex = vertexList.stream()
                .filter(vertex -> "/A100C112004".equals(vertex.getVertexName()))
                .findFirst();
        if (foundVertex.isPresent()) {
            Vertex vertex = foundVertex.get();
            // 查找从vertex到图中所有其他顶点的所有路径
            Map<Vertex, List<List<Vertex>>> pathsFromA = adjacencyList1.findAllPathsFrom(vertex);

            // 打印结果
            for (Map.Entry<Vertex, List<List<Vertex>>> entry : pathsFromA.entrySet()) {
                System.out.println("Paths from " + vertex.getVertexName() + " to " + entry.getKey().getVertexName() + ":");
                for (List<Vertex> path : entry.getValue()) {
                    System.out.println(path.stream().map(Vertex::getVertexName).collect(Collectors.joining(" -> ")));

                    // 打印子路径
                    List<List<Vertex>> subpaths = adjacencyList1.generateSubpaths(path);
                    System.out.println("Subpaths:");
                    for (List<Vertex> subpath : subpaths) {
                        System.out.println(subpath.stream().map(Vertex::getVertexName).collect(Collectors.joining(" -> ")));
                    }
                }
            }
        } else {
            System.out.println("未找到顶点");
        }

//        /A100S040002
//        /A100C341001  /A100C346002
//        /A100C341001  /A100C353002
//        /A100C279001  /A100C279002
//        /A100C112017  /A100C039012
//        /A100B059001  /A100C257005
//        /A100B001001  /A100C256
//        adjacencyList.findAllPaths("/A100C112017","/A100C039012"); // 至少一个小时以上（注释cros中的代码） 耗时389，输出2088条路径（不注释cros中的代码）
//        adjacencyList.findAllPaths("/A100B001001","/A100C256"); // 无路径输出（注释cros中的代码） 耗时121，输出152条路径（不注释cros中的代码）
//        adjacencyList.findAllPaths("/A100C341001","/A100C346002"); // 耗时 11 毫秒（注释cros中的代码） 耗时8，输出 161条路径（不注释cros中的代码）
//        adjacencyList.findAllPaths("/A100C341001","/A100C353002"); // 耗时 8 毫秒（注释cros中的代码）  耗时44，输出 133条路径（不注释cros中的代码）
//        adjacencyList.findAllPaths("/A100B059001","/A100C257005"); // 耗时 2 毫秒 但没有输出任何路径（注释cros中的代码）   耗时2，并没有输出任何路径（不注释cros中的代码）
//        adjacencyList.findAllPaths("/A100C039011","/A100C062013"); // 仅输出一条路径且计算时间过长也没有计算出下一条路径（注释cros中的代码） 耗时1124，输出10条路径（不注释cros中的代码）
        long time2 = System.currentTimeMillis();
        System.out.println("耗时："+(time2-time1));
    }

    public void getConnections(String componentName,List<LinkedHashMap<String, String>> bridgeMap){
        System.out.println("componentName: "+componentName);
        for (int i = 0; i < bridgeMap.size(); i++) {
            if(componentName.equals(bridgeMap.get(i).get("1"))){
//                当检索的元件属于 key=Cable tray
                if(i >= 2 && i <= cableBuriedIndex-1) {
                    if ("BRAN".equals(bridgeMap.get(i).get("2"))) { // 当元件类型为BRAN时
                        Map<String, Integer> map = getCount(bridgeMap.get(i).get("1"));
                        Integer count = map.get("count");
                        Integer firstIndex = map.get("firstIndex");
                        String cmpName = bridgeMap.get(i).get("1"); // 元件名称
                        String startCmpName = bridgeMap.get(i).get("7"); // 元件的起点连接名称
                        String tailCmpName = bridgeMap.get(i).get("8"); // 元件的尾点连接名称

//                        获取元件起点连接的坐标
                        String[] pointArr = bridgeMap.get(i).get("6").split(";");

                        int x = Integer.parseInt(pointArr[0]);
                        int y = Integer.parseInt(pointArr[1]);
                        int z = Integer.parseInt(pointArr[2]);
                        Point p1 = new Point(x, y ,z);

                        if (startCmpName!=null && startCmpName.length() == 12){    // 如果元件的起点连接不为空且起点连接的是子元件
                            String startConnection = startCmpName;
                            String startConnectTo = "";
                            if(count == 1){
                                startConnectTo = bridgeMap1.get(firstIndex).get("1");
                            } else {
                                startConnectTo = bridgeMap1.get(firstIndex + 1).get("1");
                            }
                            adjacencyList.addEdge(startConnectTo,startConnection);
//                            getConnections(startConnectTo,bridgeMap1);
                        } else if(startCmpName!=null && startCmpName.length() == 9){  // 如果元件的起点连接不为空且起点连接不是子元件
                            for (int j = 0; j < bridgeMap.size(); j++) {
                                // 判断元件的起点连接具体连接到元件的哪一个连接点（分为两种情况）
                                if(startCmpName.equals(bridgeMap.get(j).get("1")) && bridgeMap.get(j).get("7")!=null && cmpName.equals(bridgeMap.get(j).get("7"))){
                                    // 1.如果元件的起点连接 连接的元件的起点连接与原本元件的名称相同
                                    Map<String, Integer> map11 = getCount(cmpName);
                                    Integer count1 = map11.get("count");
                                    Integer firstIndex11 = map11.get("firstIndex");
                                    String startConnectTo = "";
                                    if(count1 == 1){
                                        startConnectTo = bridgeMap1.get(firstIndex11).get("1");
                                    } else {
                                        startConnectTo = bridgeMap1.get(firstIndex11 + 1).get("1");
                                    }

                                    adjacencyList.addEdge(startConnectTo,startCmpName);
//                                    getConnections(startConnectTo,bridgeMap1);
                                } else if(startCmpName.equals(bridgeMap.get(j).get("1")) && bridgeMap.get(j).get("8")!=null && cmpName.equals(bridgeMap.get(j).get("8"))){
                                    // 2.如果元件的起点连接 连接的元件的尾点连接与原本元件的名称相同
                                    Map<String, Integer> map12 = getCount(cmpName);
                                    Integer count12 = map12.get("count");
                                    Integer firstIndex12 = map12.get("firstIndex");
                                    String startConnectTo = "";
                                    if(count12 == 1){
                                        startConnectTo = bridgeMap1.get(firstIndex12).get("1");
                                    } else {
                                        startConnectTo = bridgeMap1.get(firstIndex12 + 1).get("1");
                                    }

                                    Map<String, Integer> map13 = getCount(startCmpName);
                                    Integer count13 = map13.get("count");
                                    Integer firstIndex13 = map13.get("firstIndex");
                                    String startConnectTo3 = "";
                                    if(count13 == 2){
                                        startConnectTo3 = bridgeMap1.get(firstIndex13 + 1).get("1");
                                    } else if(count13 > 2) {
                                        startConnectTo3 = bridgeMap1.get(firstIndex13+count13-1).get("1");
                                    } else if(count == 1){
                                        startConnectTo3 = bridgeMap1.get(firstIndex13).get("1");
                                    }
                                    adjacencyList.addEdge(startConnectTo,startConnectTo3);
//                                    getConnections(startConnectTo3,bridgeMap1);
                                }
                            }
                        }

                        if (bridgeMap.get(i).get("8")!=null && bridgeMap.get(i).get("8").length() == 12){    // 如果元件的尾点连接不为空且尾点连接的是子元件
                            String endConnection = bridgeMap.get(i).get("8");
                            String  startConnectTo = "";
                            if(count==2){
                                startConnectTo = bridgeMap1.get(firstIndex + 1).get("1");
                            } else if(count>2){
                                startConnectTo = bridgeMap1.get(firstIndex+count-1).get("1");
                            } else if(count == 1){
                                startConnectTo = bridgeMap1.get(firstIndex).get("1");
                            }
                            adjacencyList.addEdge(startConnectTo,endConnection);
//                            getConnections(startConnectTo,bridgeMap1);
                        } else if(bridgeMap.get(i).get("8")!=null && bridgeMap.get(i).get("8").length() == 9){  // 如果元件的尾点连接不为空且尾点连接不是子元件
                            for (int j = 0; j < bridgeMap.size(); j++) {
                                // 判断元件的尾点连接具体连接到元件的哪一个连接点（分为两种情况）
                                if(tailCmpName.equals(bridgeMap.get(j).get("1")) && bridgeMap.get(j).get("7")!=null && cmpName.equals(bridgeMap.get(j).get("7"))){
                                    //   1.如果元件的尾点连接 连接的元件的起点连接与原本元件的名称相同 （元件的尾点连接 连接到 另一个元件的起点连接）
                                    Map<String, Integer> map21 = getCount(cmpName);
                                    Integer count21 = map21.get("count");
                                    Integer firstIndex21 = map21.get("firstIndex");
                                    String endConnectTo1 = "";
                                    if(count21 == 2){
                                        endConnectTo1 = bridgeMap1.get(firstIndex21 + 1).get("1");
                                    } else if(count21 > 2) {
                                        endConnectTo1 = bridgeMap1.get(firstIndex21+count21-1).get("1");
                                    } else if(count21 == 1) {
                                        endConnectTo1 = bridgeMap1.get(firstIndex21).get("1");
                                    }
                                    Map<String, Integer> map22 = getCount(tailCmpName);
                                    Integer firstIndex22 = map22.get("firstIndex");
                                    String startConnectTo = bridgeMap1.get(firstIndex22 + 1).get("1");
                                    adjacencyList.addEdge(endConnectTo1,startConnectTo);
//                                    getConnections(endConnectTo1,bridgeMap1);
                                } else if(tailCmpName.equals(bridgeMap.get(j).get("1")) && bridgeMap.get(j).get("8")!=null && cmpName.equals(bridgeMap.get(j).get("8"))){
                                    // 2.如果元件的尾点连接 连接的元件的尾点连接与原本元件的名称相同 （元件的尾点连接 连接到 另一个元件的尾点连接）
                                    Map<String, Integer> map23 = getCount(cmpName);
                                    Integer count23 = map23.get("count");
                                    Integer firstIndex23 = map23.get("firstIndex");
                                    String endConnectTo1 = "";
                                    if(count23 == 2){
                                        endConnectTo1 = bridgeMap1.get(firstIndex23 + 1).get("1");
                                    } else if(count23 > 2) {
                                        endConnectTo1 = bridgeMap1.get(firstIndex23+count23-1).get("1");
                                    } else if(count23 == 1) {
                                        endConnectTo1 = bridgeMap1.get(firstIndex23).get("1");
                                    }
                                    Map<String, Integer> map21 = getCount(tailCmpName);
                                    Integer firstIndex21 = map21.get("firstIndex");
                                    String startConnectTo = bridgeMap1.get(firstIndex21 + 1).get("1");
                                    adjacencyList.addEdge(endConnectTo1,startConnectTo);
//                                    getConnections(endConnectTo1,bridgeMap1);
                                }
                            }
                        }
                    }

                    if ("TEE".equals(bridgeMap.get(i).get("2"))) { // 当元件类型为TEE时
                        String TEEName = bridgeMap.get(i).get("1");
                        if(bridgeMap.get(i).get("9")!=null && bridgeMap.get(i).get("9").length()==12){
                            //                        当TEE的节点连接为某个子元件时，直接添加到TEE的邻接关系中
                            adjacencyList.addEdge(bridgeMap.get(i).get("1"),bridgeMap.get(i).get("9"));
//                            getConnections(bridgeMap.get(i).get("9"),bridgeMap1);
                        } else if(bridgeMap.get(i).get("9")!=null && bridgeMap.get(i).get("9").length()==9){
                            //                        当TEE的节点连接为某个元件时，则需要进行判断具体是元件中的哪一个点连接三通
                            String nodeConnection = bridgeMap.get(i).get("9"); // 节点连接

                            Map<String, Integer> teeMap1 = getCount(nodeConnection);
                            Integer teeCount = teeMap1.get("count");
                            Integer teeFirstIndex1 = teeMap1.get("firstIndex");
                            for (int j = 0; j < bridgeMap.size(); j++) {
                                if(nodeConnection.equals(bridgeMap.get(j).get("1")) && bridgeMap.get(j).get("7")!=null && TEEName.equals(bridgeMap.get(j).get("7"))){
                                    // 如果三通的节点连接等于另一个节点的起点连接
                                    String startConnectTo = "";
                                    if(teeCount == 1){
                                        startConnectTo = bridgeMap1.get(teeFirstIndex1).get("1");
                                    } else {
                                        startConnectTo = bridgeMap1.get(teeFirstIndex1 + 1).get("1");
                                    }
                                    adjacencyList.addEdge(TEEName,startConnectTo);
                                } else if(nodeConnection.equals(bridgeMap.get(j).get("1")) && bridgeMap.get(j).get("8")!=null && TEEName.equals(bridgeMap.get(j).get("8"))){
//                                    如果三通的节点连接等于另一个节点的尾点连接
                                    String endConnectTo = "";
                                    if(teeCount==2){
                                        endConnectTo = bridgeMap1.get(teeFirstIndex1 + 1).get("1");
                                    } else if (teeCount>2) {
                                        endConnectTo = bridgeMap1.get(teeFirstIndex1+teeCount-1).get("1");
                                    } else if(teeCount==1) {
                                        endConnectTo = bridgeMap1.get(teeFirstIndex1).get("1");
                                    }
                                    adjacencyList.addEdge(TEEName,endConnectTo);
//                                    getConnections(endConnectTo,bridgeMap1);
                                }
                            }
                        }
                    }

                    if ("CROS".equals(bridgeMap.get(i).get("2"))) { // 当元件类型为CROS时
                        String CROSName = bridgeMap.get(i).get("1");
//                        首先判断CROS的节点连接的是一个元件还是两个元件
                        if (bridgeMap.get(i).get("9")!=null){
                            String[] split = bridgeMap.get(i).get("9").split(";");
                            for (int i1 = 0; i1 < split.length; i1++) {
                                String cmpName = split[i1]; // 获取元件名称
//                                getConnections(cmpName,bridgeMap1);
                                if(cmpName.length() == 12){ // 如果元件是子元件，则直接将其添加到CROS的连接关系中
                                    adjacencyList.addEdge(CROSName,cmpName);
                                }
                                if(cmpName.length()==9){ // 如果不是子元件，则进行相关判断
                                    // 当CROS的节点连接为某个元件时，需要进行判断具体是与元件中的哪一个点连接
                                    Map<String, Integer> crosMap1 = getCount(cmpName);
                                    Integer crosCount = crosMap1.get("count");
                                    Integer crosFirstIndex = crosMap1.get("firstIndex");
                                    if(crosCount == 1){
                                        // 当CROS的节点连接为某个元件时且这个元件没有子元件
                                        adjacencyList.addEdge(CROSName, bridgeMap1.get(crosFirstIndex).get("1"));
                                        continue;
                                    }

                                    for (int j = 0; j < bridgeMap.size(); j++) {
                                        if(cmpName.equals(bridgeMap.get(j).get("1")) && bridgeMap.get(j).get("7")!=null && CROSName.equals(bridgeMap.get(j).get("7"))){
                                            // 如果四通的节点连接等于另一个节点的起点连接
                                            String startConnectTo = bridgeMap1.get(crosFirstIndex + 1).get("1");
                                            adjacencyList.addEdge(CROSName,startConnectTo);
//                                            getConnections(startConnectTo,bridgeMap1);
                                        } else if(cmpName.equals(bridgeMap.get(j).get("1")) && bridgeMap.get(j).get("8")!=null && CROSName.equals(bridgeMap.get(j).get("8"))){
                                            //                                    如果四通的节点连接等于另一个节点的尾点连接
                                            String endConnectTo = "";
                                            if(crosCount==2){
                                                endConnectTo = bridgeMap1.get(crosFirstIndex + 1).get("1");
                                            } else if (crosCount>2) {
                                                endConnectTo = bridgeMap1.get(crosFirstIndex+crosCount-1).get("1");
                                            } else if (crosCount==1) {
                                                endConnectTo = bridgeMap1.get(crosFirstIndex).get("1");
                                            }
                                            adjacencyList.addEdge(CROSName,endConnectTo);
//                                            getConnections(endConnectTo,bridgeMap1);
                                        }
                                    }
                                }
                            }
                        }
                    }

                    if ("ATTA-EMBE".equals(bridgeMap.get(i).get("2"))) { // 当元件类型为ATTA-EMBE时
//                        找到子元件所在的元件
                        String cmpName = bridgeMap.get(i).get("1").substring(0,9);
                        System.out.println("ATTA-EMBE所在的元件名称："+cmpName);
                        Map<String, Integer> attaembeMap = getCount(cmpName);
                        Integer attaembeCount = attaembeMap.get("count");
                        Integer attaembeFirstIndex = attaembeMap.get("firstIndex");

                        for (int i1 = 0; i1 < bridgeMap.size(); i1++) {
                            if(cmpName.equals(bridgeMap.get(i1).get("1"))){
                                if(bridgeMap.get(i1).get("7")!=null && bridgeMap.get(i1).get("7").length()==12){
                                    //                        判断元件的起点连接是否为空，如果不为空且它是子元件 就将其添加到 子元件 的连接关系中
                                    adjacencyList.addEdge(bridgeMap.get(i1).get("1"),bridgeMap.get(i1).get("7"));
//                                    getConnections(bridgeMap.get(i1).get("7"),bridgeMap1);
                                } else if (bridgeMap.get(i1).get("7")!=null && bridgeMap.get(i1).get("7").length()==9){
                                    //                        判断元件的起点连接是否为空，如果不为空且它不是子元件 就查找具体是与哪个元件的哪个点连接
                                    String startConnection = bridgeMap.get(i1).get("7");
                                    Map<String, Integer> startMap = getCount(startConnection);
                                    Integer startCount = startMap.get("count");
                                    Integer startFirstIndex = startMap.get("firstIndex");
                                    for (int j = 0; j < bridgeMap.size(); j++) {
                                        if(startConnection.equals(bridgeMap.get(j).get("1")) &&  bridgeMap.get(j).get("7")!=null && cmpName.equals(bridgeMap.get(j).get("7"))){
                                            String startConnectTo = "";
                                            if(startCount == 1){
                                                startConnectTo = bridgeMap1.get(startFirstIndex).get("1");
                                            } else {
                                                startConnectTo = bridgeMap1.get(startFirstIndex + 1).get("1");
                                            }
                                            adjacencyList.addEdge(startConnectTo,bridgeMap.get(i).get("1"));
//                                            getConnections(startConnectTo,bridgeMap1);
                                        } else if(startConnection.equals(bridgeMap.get(j).get("1")) && bridgeMap.get(j).get("8")!=null && cmpName.equals(bridgeMap.get(j).get("8"))){
                                            String startConnectTo = "";
                                            if(startCount==2){
                                                startConnectTo = bridgeMap1.get(startFirstIndex + 1).get("1");
                                            } else if (startCount>2) {
                                                startConnectTo = bridgeMap1.get(startFirstIndex+startCount-1).get("1");
                                            } else if (startCount==1) {
                                                startConnectTo = bridgeMap1.get(startFirstIndex).get("1");
                                            }
                                            adjacencyList.addEdge(bridgeMap.get(i).get("1"),startConnectTo);
//                                            getConnections(startConnectTo,bridgeMap1);
                                        }
                                    }
                                }

                                if(bridgeMap.get(i1).get("8")!=null && bridgeMap.get(i1).get("8").length()==12){
                                    //                        判断元件的尾点连接是否为空，如果不为空且它是子元件 就将其添加到 子元件 的连接关系中
                                    adjacencyList.addEdge(bridgeMap.get(i1).get("1"),bridgeMap.get(i1).get("8"));
//                                    getConnections(bridgeMap.get(i1).get("8"),bridgeMap1);
                                } else if (bridgeMap.get(i1).get("8")!=null && bridgeMap.get(i1).get("8").length()==9){
                                    //                        判断元件的尾点连接是否为空，如果不为空且它不是子元件 就查找具体是与哪个元件的哪个点连接
                                    String tailConnection = bridgeMap.get(i1).get("8");
                                    Map<String, Integer> tailMap = getCount(tailConnection);
                                    Integer tailCount = tailMap.get("count");
                                    Integer tailFirstIndex = tailMap.get("firstIndex");
                                    for (int j = 0; j < bridgeMap.size(); j++) {
                                        if(tailConnection.equals(bridgeMap.get(j).get("1")) &&  bridgeMap.get(j).get("7")!=null && cmpName.equals(bridgeMap.get(j).get("7"))){
                                            String startConnectTo = "";
                                            if(tailCount == 1){
                                                startConnectTo = bridgeMap1.get(tailFirstIndex).get("1");
                                            } else {
                                                startConnectTo = bridgeMap1.get(tailFirstIndex + 1).get("1");
                                            }
                                            adjacencyList.addEdge(startConnectTo,bridgeMap.get(i).get("1"));
//                                            getConnections(startConnectTo,bridgeMap1);
                                        } else if(tailConnection.equals(bridgeMap.get(j).get("1")) && bridgeMap.get(j).get("8")!=null && cmpName.equals(bridgeMap.get(j).get("8"))){
                                            String endConnectTo = "";
                                            if(tailCount==2){
                                                endConnectTo = bridgeMap1.get(tailFirstIndex + 1).get("1");
                                            } else if (tailCount>2) {
                                                endConnectTo = bridgeMap1.get(tailFirstIndex+tailCount-1).get("1");
                                            } else if (tailCount==1) {
                                                endConnectTo = bridgeMap1.get(tailFirstIndex).get("1");
                                            }
                                            adjacencyList.addEdge(bridgeMap.get(i).get("1"),endConnectTo);
//                                            getConnections(endConnectTo,bridgeMap1);
                                        }
                                    }
                                }
                            }
                        }
//                        getConnections(cmpName,bridgeMap1);
                    }

                    if ("ATTA".equals(bridgeMap.get(i).get("2"))) { // 当元件类型为ATTA时

                    }

                }

                //                当检索的元件属于 key=Cable buried pipe
                if(i >= cableBuriedIndex+2 && i <= cableTrenchIndex-1) {
                    if("BEND".equals(bridgeMap.get(i).get("2"))){
                        String bendName = bridgeMap.get(i).get("1").substring(0,9);
                        for (int j = cableBuriedIndex+2; j < cableTrenchIndex-1; j++) {
                            if(bendName.equals(bridgeMap.get(j).get("1")) && bridgeMap.get(j).get("8")!=null && bridgeMap.get(j).get("8").length()==12){
                                adjacencyList.addEdge(bridgeMap.get(i).get("1"),bridgeMap.get(j).get("8"));
                            }
                        }
                    }
                }

                //   当检索的元件属于 key=Cable shift
                if(i >= CableShiftIndex+2 && i < bridgeMap.size()) {
                    if ("NOZZ".equals(bridgeMap.get(i).get("2")) && bridgeMap.get(i).get("5")!=null && bridgeMap.get(i).get("5").length() == 12) { // 当元件类型为NOZZ 且 元件的节点连接为子元件时
                        adjacencyList.addEdge(bridgeMap.get(i).get("1"),bridgeMap.get(i).get("5"));
                        getConnections(bridgeMap.get(i).get("5"),bridgeMap1);
                    } else if ("NOZZ".equals(bridgeMap.get(i).get("2")) && bridgeMap.get(i).get("5")!=null && bridgeMap.get(i).get("5").length() == 9) { // 当元件类型为NOZZ 且 元件的节点连接不是子元件时
//                        获取NOZZ的名称
                        String nozzName = bridgeMap.get(i).get("5");
//                        获取元件的名称
                        String cmpName = bridgeMap.get(i).get("5");
//                        根据元件名称查找元件的位置，以及元件下是否有子元件，有几个子元件
                        Map<String, Integer> cmpMap = getCount(cmpName);
                        Integer cmpCount = cmpMap.get("count");
                        Integer cmpFirstIndex = cmpMap.get("firstIndex");
//                        查找元件的起点连接和尾点连接
                        for (int j = 0; j < bridgeMap.size(); j++) {
                            if(cmpName.equals(bridgeMap.get(j).get("1")) && bridgeMap.get(j).get("7")!=null && nozzName.equals(bridgeMap.get(j).get("7"))){
//                                如果元件的起点连接与nozz的名称相等
                                String startConnectTo = "";
                                if(cmpCount == 1){
                                    startConnectTo = bridgeMap1.get(cmpFirstIndex).get("1");
                                } else {
                                    startConnectTo = bridgeMap1.get(cmpFirstIndex+1).get("1");
                                }
                                adjacencyList.addEdge(nozzName,startConnectTo); // 将获取到的名称添加到nozzName的连接关系中
                            } else if(cmpName.equals(bridgeMap.get(j).get("1")) && bridgeMap.get(j).get("8")!=null && nozzName.equals(bridgeMap.get(j).get("8"))){
//                                如果元件的尾点连接和nozzName的名称相等
                                String tailConntectTo = "";
                                if(cmpCount==1){
                                    tailConntectTo = bridgeMap1.get(cmpFirstIndex).get("1");
                                } else if(cmpCount==2){
                                    tailConntectTo = bridgeMap1.get(cmpFirstIndex + 1).get("1");
                                } else if(cmpCount>2){
                                    tailConntectTo = bridgeMap1.get(cmpFirstIndex+cmpCount-1).get("1");
                                }
                                adjacencyList.addEdge(nozzName,tailConntectTo);
                            }
                        }
                    }
                }
            }
        }
    }

    public Map<String, Integer> getCount(String cmpName){
        Map<String, Integer> resMap = new LinkedHashMap<>();
        // 查找包含目标字符串的数据数量
        int count = (int) bridgeMap1.stream()
                .filter(map -> map.containsKey("1") && map.get("1").contains(cmpName))
                .count();
        resMap.put("count",count);

        // 查找第一条包含目标字符串的数据的下标
        OptionalInt firstIndexOptional = IntStream.range(0, bridgeMap1.size())
                .filter(index -> bridgeMap1.get(index).containsKey("1") && bridgeMap1.get(index).get("1").contains(cmpName))
                .findFirst();

        int firstIndex = 0;
        if (firstIndexOptional.isPresent()) {
            firstIndex = firstIndexOptional.getAsInt();
        }
        resMap.put("firstIndex",firstIndex);
        return resMap;
    }

    public void buildAdjacencyList(List<LinkedHashMap<String, String>> bridgeMap){
        List<Map<String,Object>> list = new ArrayList<>();
        for (int i = 2; i < cableBuriedIndex-1; i++) {
            if(bridgeMap.get(i).get("2").equals("BRAN")){
                Map nameMap = new LinkedHashMap();
                nameMap.put("name",bridgeMap.get(i).get("1"));

                list.add(nameMap);
            }
        }

//        将同一元件下的子元件之间建立连接关系
        for (int i = 0; i < list.size(); i++) {
//            getConnections(list.get(i).get("name").toString(),bridgeMap1);
            Map<String, Integer> cmpMap = getCount(list.get(i).get("name").toString());
            Integer count = cmpMap.get("count");
            Integer firstIndex = cmpMap.get("firstIndex");
            for (int i1 = firstIndex+1; i1 < firstIndex+count-1; i1++) {
                LinkedHashMap<String, String> currentMap = bridgeMap.get(i1);
                LinkedHashMap<String, String> nextMap = bridgeMap.get(i1 + 1);

                // 获取当前元素和下一个元素的名称
                String currentName = currentMap.get("1");
                String nextName = nextMap.get("1");

                // 获取当前元素和下一元素的类型
                String currentType = currentMap.get("2");
                String nextType = nextMap.get("2");

//                if(currentType != null && (currentType.equals("TEE") || currentType.equals("CROS") || currentType.equals("ATTA-EMBE"))){
                if(currentType != null && (currentType.equals("TEE") || currentType.equals("CROS"))){
                    getConnections(currentName,bridgeMap1);
                }

//                if(nextType != null && (nextType.equals("TEE") || nextType.equals("CROS") || nextType.equals("ATTA-EMBE"))){
                if(nextType != null && (nextType.equals("TEE") || nextType.equals("CROS"))){
                    getConnections(nextName,bridgeMap1);
                }

                // 检查两个元素是否都包含目标子字符串
                if (currentName != null && nextName != null ) {
                    // 如果都包含，建立邻接关系
                    adjacencyList.addEdge(currentName, nextName);
                }
            }
        }
    }

    public void buildBuriedPipeConnection(List<LinkedHashMap<String, String>> bridgeMap){
        for (int i = cableBuriedIndex+2; i < cableTrenchIndex-1; i++) {
//            if(bridgeMap.get(i).get("2").equals("BRAN")){
//                // 获取元件名称
//               String cmpName = bridgeMap.get(i).get("1");
//               getConnections(cmpName,bridgeMap1);
//            }
            if(bridgeMap.get(i).get("2").equals("BEND")){
                // 获取元件名称
                String cmpName = bridgeMap.get(i).get("1");
                getConnections(cmpName,bridgeMap1);
            }
        }
    }

    public void buildCableShiftConnection(List<LinkedHashMap<String, String>> bridgeMap){
        for (int i = CableShiftIndex+2; i < bridgeMap.size(); i++) {
            if(bridgeMap.get(i).get("2").equals("NOZZ")){
                // 获取元件名称
                String cmpName = bridgeMap.get(i).get("1");
                getConnections(cmpName,bridgeMap1);
            }
        }
    }

}
