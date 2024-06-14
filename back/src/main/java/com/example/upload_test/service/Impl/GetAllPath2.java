package com.example.upload_test.service.Impl;

import com.example.upload_test.entity.AdjacencyList;
import com.example.upload_test.entity.Component;
import org.springframework.stereotype.Service;

import java.io.BufferedWriter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.*;

@Service
public class GetAllPath2 {

    private List<LinkedHashMap<String, String>> bridgeMap1;
    private List<String> componentList = new ArrayList<>();
    private Map<String,Component> componentMap = new LinkedHashMap<>();
    private List<LinkedHashMap<String,Object>> totalPath = new ArrayList<>(); // 用于存储所有路径的集合
    int cableTrayIndex = 0;
    int cableBuriedIndex = 0;
    int cableTrenchIndex = 0;
    int CablePipeIndex = 0;
    int CableShiftIndex = 0;
    // 用于存储路径的邻接表
    private AdjacencyList adjacencyList = new AdjacencyList();


    public void getAllPath(List<LinkedHashMap<String, String>> bridgeMap){
        bridgeMap1 = bridgeMap;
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
                adjacencyList.addVertex(bridgeMap1.get(i).get("1"));
            }
        }


//        将集合中的数据转换为Component对象列表
        List<Component> componentList1 = new ArrayList<>();
//        key=Cable tray
        for (int i = 2; i < cableBuriedIndex; i++) {
            Component component = new Component();
            component.setName(bridgeMap1.get(i).get("1"));
            component.setType(bridgeMap1.get(i).get("2"));
            component.setSize(bridgeMap1.get(i).get("3"));
            if("BRAN".equals(bridgeMap1.get(i).get("2"))){
                component.setStartPoint(bridgeMap1.get(i).get("4"));
                component.setTailPoint(bridgeMap1.get(i).get("5"));
                component.setStartConnection(componentMap.get(bridgeMap1.get(i).get("7"))); // 设置起点连接
                component.setTailConnection(componentMap.get(bridgeMap1.get(i).get("8"))); // 设置尾点连接
                component.setCableType(bridgeMap1.get(i).get("10"));
                component.setRatio(bridgeMap1.get(i).get("11"));
            } else if("ELBO".equals(bridgeMap1.get(i).get("2")) || "BEND".equals(bridgeMap1.get(i).get("2")) || "ATTA-EMBE".equals(bridgeMap1.get(i).get("2")) || "ATTA".equals(bridgeMap1.get(i).get("2")) ){
                component.setNodePoint(bridgeMap1.get(i).get("6"));
            } else if("TEE".equals(bridgeMap1.get(i).get("2")) || "CROS".equals(bridgeMap1.get(i).get("2"))){
                component.setNodePoint(bridgeMap1.get(i).get("6"));  // 设置节点坐标
                component.setNodeConnection(componentMap.get(bridgeMap1.get(i).get("9"))); // 设置节点连接
            }


            componentList1.add(component);
            componentMap.put(bridgeMap1.get(i).get("1"),component);
        }

//      key=Cable buried pipe 如果电缆类型为埋管
        for (int i = cableBuriedIndex+2; i < cableTrenchIndex; i++) {
            Component component = new Component();
            component.setName(bridgeMap1.get(i).get("1"));
            component.setType(bridgeMap1.get(i).get("2"));
            component.setPipeDiameter(bridgeMap1.get(i).get("3"));
            if("BRAN".equals(bridgeMap1.get(i).get("2"))){
                component.setStartPoint(bridgeMap1.get(i).get("4"));
                component.setTailPoint(bridgeMap1.get(i).get("5"));
                component.setDistributorPoint(bridgeMap1.get(i).get("7")); // 设置配电点
                component.setMountBridgeNode(componentMap.get(bridgeMap1.get(i).get("8"))); // 设置上桥架点
                component.setCableType(bridgeMap1.get(i).get("9")); // 设置电缆类型
                component.setRatio(bridgeMap1.get(i).get("10")); // 设置容积率
            } else if("BEND".equals(bridgeMap1.get(i).get("2"))){
                component.setNodePoint(bridgeMap1.get(i).get("6")); // 设置节点坐标
            }

            componentList1.add(component);
            componentMap.put(bridgeMap1.get(i).get("1"),component);
        }

        //      key=Cable trench
        for (int i = cableTrenchIndex+2; i < CablePipeIndex; i++) {
            Component component = new Component();
            component.setName(bridgeMap1.get(i).get("1"));
            component.setType(bridgeMap1.get(i).get("2"));

            if("BRAN".equals(bridgeMap1.get(i).get("2"))){
                component.setSize(bridgeMap1.get(i).get("3"));
                component.setStartPoint(bridgeMap1.get(i).get("4"));
                component.setTailPoint(bridgeMap1.get(i).get("5"));
                component.setStartConnection(componentMap.get(bridgeMap1.get(i).get("7"))); // 设置起点连接
                component.setTailConnection(componentMap.get(bridgeMap1.get(i).get("8"))); // 设置尾点连接
            } else if("TEXT".equals(bridgeMap1.get(i).get("2"))){
                component.setCableType(bridgeMap1.get(i).get("10"));
                component.setRatio(bridgeMap1.get(i).get("11"));
                component.setSingleOrString(bridgeMap1.get(i).get("12"));
                component.setLayerNumber(bridgeMap1.get(i).get("13"));
                component.setSeparationDistance(bridgeMap1.get(i).get("14"));
                component.setSupportWidth(bridgeMap1.get(i).get("15"));
            } else if("TEE".equals(bridgeMap1.get(i).get("2")) || "CROS".equals(bridgeMap1.get(i).get("2"))){
                component.setSize(bridgeMap1.get(i).get("3"));
                component.setNodePoint(bridgeMap1.get(i).get("6"));
                component.setNodeConnection(componentMap.get(bridgeMap1.get(i).get("9"))); // 设置节点连接
            } else if("ELBO".equals(bridgeMap1.get(i).get("2"))){
                component.setSize(bridgeMap1.get(i).get("3"));
                component.setNodePoint(bridgeMap1.get(i).get("6"));
            } else if("ATTA-EMBE".equals(bridgeMap1.get(i).get("2"))){
                component.setNodePoint(bridgeMap1.get(i).get("6"));
            }

            componentList1.add(component);
            componentMap.put(bridgeMap1.get(i).get("1"),component);
        }

//        key=Cable shift 如果电缆类型为竖井
        for (int i = CableShiftIndex+2; i < bridgeMap1.size(); i++) {
            Component component = new Component();
            component.setName(bridgeMap1.get(i).get("1"));
            component.setType(bridgeMap1.get(i).get("2"));
            if("EQUI".equals(bridgeMap1.get(i).get("2"))){
                component.setSize(bridgeMap1.get(i).get("3"));
                component.setNodePoint(bridgeMap1.get(i).get("4"));
            } else if("NOZZ".equals(bridgeMap1.get(i).get("2"))){
                component.setNodePoint(bridgeMap1.get(i).get("4"));
                component.setNodeConnection(componentMap.get(bridgeMap1.get(i).get("5"))); // 设置节点连接
            } else if("TEXT".equals(bridgeMap1.get(i).get("2"))){
                component.setCableType(bridgeMap1.get(i).get("6"));
                component.setRatio(bridgeMap1.get(i).get("7"));
            }

            componentList1.add(component);
            componentMap.put(bridgeMap1.get(i).get("1"),component);
        }
//        System.out.println("********* componentList1 ********:"+componentList1.toString());
        // 创建文件输出流和缓冲输出流
        try {
            FileOutputStream outputStream = new FileOutputStream("D:\\output.txt");
            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(outputStream));

            // 遍历List集合并写入文件
            for (Component element : componentList1) {
                writer.write(element.toString());
                writer.newLine(); // 换行
            }

            // 关闭输出流
            writer.close();
            outputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }


        String startPoint = "/A100C254";
        String destination = "/A100C059";
        componentList.add("测试");
        getConnections(startPoint,bridgeMap1);
        System.out.println("componentList*********:"+componentList.toString());

//        打印 邻接表数据
        adjacencyList.printGraph();
    }

    /**
     * 1.首先要判断元件的类型是属于哪种类型
     *  1.1 如果是BRNA类型，就查找元件的起点连接和尾点连接，同时查找该元件下的三通和四通（查找所有可能的路径）
     *  1.2 如果是TEE类型（即三通）,就查找它所在的元件中的所有路
     *  1.3 如果是CROS类型（即四通），就查找与它相通的两个元件中的所有路
     *
     * @param componentName
     * @param bridgeMap
     */
    public void getConnections(String componentName,List<LinkedHashMap<String, String>> bridgeMap){
        System.out.println("componentName: "+componentName);
        for (int i = 0; i < bridgeMap.size(); i++) {
            if(componentName.equals(bridgeMap.get(i).get("1"))){ // 如果元件的名称可以在集合中找到，就获取它的起点连接，然后再根据它的起点连接继续查找
                if("BRAN".equals(bridgeMap.get(i).get("2"))){ // 如果元件类型为BRAN
                    if(bridgeMap.get(i).get("7")!=null){
                        String startConnection = bridgeMap.get(i).get("7");
                        if(!componentList.contains(startConnection)) {
                            System.out.println(i+": "+startConnection);
                            componentList.add(startConnection);
                            //   将边添加到邻接表中
                            adjacencyList.addEdge(componentName,startConnection);
                            getConnections(startConnection,bridgeMap);
                        }
                    }
                    if(bridgeMap.get(i).get("8")!=null){
                        String endConnection = bridgeMap.get(i).get("8");
                        if(!componentList.contains(endConnection)) {
                            System.out.println(i+": "+endConnection);
                            componentList.add(endConnection);
                            //   将边添加到邻接表中
                            adjacencyList.addEdge(componentName,endConnection);
                            getConnections(endConnection,bridgeMap);
                        }
                    }

                    //                    遍历该元件下的三通和四通
                    for (int j = 0; j < bridgeMap.size(); j++) {
                        String cmpName = bridgeMap.get(i).get("1"); // 当前行的元件名称
                        if(bridgeMap.get(j).get("1").contains(cmpName) && !componentList.contains(bridgeMap.get(j).get("1"))
                                && ("TEE".equals(bridgeMap.get(j).get("2")) || "CROS".equals(bridgeMap.get(j).get("2")))){
                            componentList.add(bridgeMap.get(j).get("1"));
                            //   将边添加到邻接表中
                            adjacencyList.addEdge(componentName,bridgeMap.get(j).get("1"));
                            getConnections(bridgeMap.get(j).get("1"), bridgeMap);
                        }
                    }

                } else if("TEE".equals(bridgeMap.get(i).get("2"))){ // 如果元件类型为TEE

                    if(bridgeMap.get(i).get("9")!=null && !bridgeMap.get(i).get("9").contains(";")) {
                        if(!componentList.contains(bridgeMap.get(i).get("9"))) {
                            System.out.println(i+": "+bridgeMap.get(i).get("9"));
                            componentList.add(bridgeMap.get(i).get("9"));
                            //   将边添加到邻接表中
                            adjacencyList.addEdge(componentName,bridgeMap.get(i).get("9"));
                            getConnections(bridgeMap.get(i).get("9"), bridgeMap);
                        }
                    }

//                    找到TEE(三通)所在的元件
                    String cmp = bridgeMap.get(i).get("1").substring(0,9);
                    if(!componentList.contains(cmp)){
//                        componentList.add(cmp);
                        adjacencyList.addEdge(componentName,cmp);
                        getConnections(cmp, bridgeMap);
                    }

//                    遍历该元件下的三通和四通
                    for (int j = 0; j < bridgeMap.size(); j++) {
                        if(bridgeMap.get(j).get("1").contains(cmp) && !componentList.contains(bridgeMap.get(j).get("1")) && !"ELBO".equals(bridgeMap.get(j).get("2")) && !"BEND".equals(bridgeMap.get(j).get("2"))){
                            componentList.add(bridgeMap.get(j).get("1"));
                            adjacencyList.addEdge(componentName,bridgeMap.get(j).get("1"));
                            getConnections(bridgeMap.get(j).get("1"), bridgeMap);
                        }
                    }

                } else if("CROS".equals(bridgeMap.get(i).get("2"))){ // 如果元件类型为CROS

                    if(bridgeMap.get(i).get("9")!=null && bridgeMap.get(i).get("9").contains(";")) {
                        String[] split = bridgeMap.get(i).get("9").split(";");
                        for (int j = 0; j < split.length; j++) {
                            if(!componentList.contains(split[j])) {
                                System.out.println(i+": "+split[j]);
                                componentList.add(split[j]);
                                adjacencyList.addEdge(componentName,split[j]);
                                getConnections(split[j], bridgeMap);
                            }
                        }
                    }
                    if(bridgeMap.get(i).get("9")!=null && !bridgeMap.get(i).get("9").contains(";") && !componentList.contains(bridgeMap.get(i).get("9"))) {
                        System.out.println(i+": "+bridgeMap.get(i).get("9"));
                        componentList.add(bridgeMap.get(i).get("9"));
                        adjacencyList.addEdge(componentName,bridgeMap.get(i).get("9"));
                        getConnections(bridgeMap.get(i).get("9"), bridgeMap);
                    }

                    //                    找到CROS所在的元件
                    String cmp = bridgeMap.get(i).get("1").substring(0,9);

                    if(!componentList.contains(cmp)){
//                        componentList.add(cmp);
                        adjacencyList.addEdge(componentName,cmp);
                        getConnections(cmp, bridgeMap);
                    }
                    //                    遍历该元件下的三通和四通
                    for (int j = 0; j < cableBuriedIndex; j++) {
                        if(bridgeMap.get(j).get("1").contains(cmp) && !componentList.contains(bridgeMap.get(j).get("1")) && !"ELBO".equals(bridgeMap.get(j).get("2")) && !"BEND".equals(bridgeMap.get(j).get("2"))){
                            componentList.add(bridgeMap.get(j).get("1"));
                            adjacencyList.addEdge(componentName,bridgeMap.get(j).get("1"));
                            getConnections(bridgeMap.get(j).get("1"), bridgeMap);
                        }
                    }
                } else if("NOZZ".equals(bridgeMap.get(i).get("2"))){
                    if(bridgeMap.get(i).get("5")!=null) {
                        System.out.println(i+": "+bridgeMap.get(i).get("5"));
                        componentList.add(bridgeMap.get(i).get("5"));
                        adjacencyList.addEdge(componentName,bridgeMap.get(i).get("5"));
                        getConnections(bridgeMap.get(i).get("5"), bridgeMap);
                    }
                }
            }
        }
    }
}
