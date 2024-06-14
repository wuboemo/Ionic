package com.example.upload_test.service.Impl;

import com.example.upload_test.entity.AdjacencyList;
import org.springframework.stereotype.Service;

import javax.servlet.ServletOutputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

@Service
public class GetAllPath {

    private List<LinkedHashMap<String, String>> bridgeMap1;
    private List<String> componentList = new ArrayList<>();
    private int numVertices;  // 顶点数量
    private List<LinkedHashMap<String,Object>> totalPath = new ArrayList<>(); // 用于存储所有路径的集合
    int cableTrayIndex = 0;
    int cableBuriedIndex = 0;
    int cableTrenchIndex = 0;
    int CablePipeIndex = 0;
    int CableShiftIndex = 0;
    // 用于存储路径的邻接表
    private AdjacencyList adjacencyList = new AdjacencyList();


    public void getAllPath(List<LinkedHashMap<String, String>> bridgeMap){
        long time1 = System.currentTimeMillis();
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
                adjacencyList.addVertex(bridgeMap1.get(i).get("1"));
            }
        }

//        for (int i = 0; i < bridgeMap.size(); i++) {
//            if((i >= cableBuriedIndex+2 && i <= cableTrenchIndex-1) && "BRAN".equals(bridgeMap.get(i).get("2"))){
//                System.out.println("上桥架节点：" + bridgeMap.get(i).get("1"));
//                getConnections(bridgeMap.get(i).get("1"),bridgeMap1);
//            }
//        }


        String startPoint = "/A100B001";
//        String destination = "/A100C059";
        componentList.add("测试");
        getConnections(startPoint,bridgeMap1);
        System.out.println("componentList*********:"+componentList.toString());
//        打印 邻接表数据
        adjacencyList.printGraph();
        ///A100C054
//        /A100C369
//        adjacencyList.findAllPaths("/A100B001","/A100C109");
        long time2 = System.currentTimeMillis();
        System.out.println("耗时" + (time2 - time1));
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
                if(i >= 2 && i <= cableBuriedIndex-1){
                    if("BRAN".equals(bridgeMap.get(i).get("2"))){ // 如果元件类型为BRAN
                        if(bridgeMap.get(i).get("7")!=null){
                            String startConnection = bridgeMap.get(i).get("7");
                            System.out.println(i+": "+startConnection);
                            //   将边添加到邻接表中
                            adjacencyList.addEdge(componentName,startConnection);
                            if(!componentList.contains(startConnection)) {
                                componentList.add(startConnection);
                                getConnections(startConnection,bridgeMap);
                            }
                        }
                        if(bridgeMap.get(i).get("8")!=null){
                            String endConnection = bridgeMap.get(i).get("8");
                            System.out.println(i+": "+endConnection);
                            //   将边添加到邻接表中
                            adjacencyList.addEdge(componentName,endConnection);
                            if(!componentList.contains(endConnection)) {
                                componentList.add(endConnection);
                                getConnections(endConnection,bridgeMap);
                            }
                        }

                        //                    遍历该元件下的三通和四通
                        for (int j = 0; j < cableBuriedIndex; j++) {
                            String cmpName = bridgeMap.get(i).get("1"); // 当前行的元件名称
                            if(bridgeMap.get(j).get("1").contains(cmpName)
                                    && ("TEE".equals(bridgeMap.get(j).get("2")) || "CROS".equals(bridgeMap.get(j).get("2"))) && !"ELBO".equals(bridgeMap.get(j).get("2")) && !"BEND".equals(bridgeMap.get(j).get("2")) && !"REDU".equals(bridgeMap.get(j).get("2"))){

                                //   将边添加到邻接表中
                                adjacencyList.addEdge(componentName,bridgeMap.get(j).get("1"));
                                if(!componentList.contains(bridgeMap.get(j).get("1"))){
                                    componentList.add(bridgeMap.get(j).get("1"));
                                    getConnections(bridgeMap.get(j).get("1"), bridgeMap);
                                }
                            }
                        }

                    } else if("TEE".equals(bridgeMap.get(i).get("2"))){ // 如果元件类型为TEE
                        //                    找到TEE(三通)所在的元件
                        String cmp = bridgeMap.get(i).get("1").substring(0,9);
                        adjacencyList.addEdge(componentName,cmp);
                        if(!componentList.contains(cmp)){
                            componentList.add(cmp);
                            getConnections(cmp, bridgeMap);
                        }

                        if(bridgeMap.get(i).get("9")!=null && !bridgeMap.get(i).get("9").contains(";")) {
                            System.out.println(i+": "+bridgeMap.get(i).get("9"));
                            //   将边添加到邻接表中
                            adjacencyList.addEdge(componentName,bridgeMap.get(i).get("9"));

                            if(!componentList.contains(bridgeMap.get(i).get("9"))) {
                                componentList.add(bridgeMap.get(i).get("9"));
                                getConnections(bridgeMap.get(i).get("9"), bridgeMap);
                            }
                        }

//                    遍历该元件下的三通和四通
                        for (int j = 0; j < cableBuriedIndex; j++) {
                            if(bridgeMap.get(j).get("1").contains(cmp) && !"ELBO".equals(bridgeMap.get(j).get("2")) && !"BEND".equals(bridgeMap.get(j).get("2")) && !"REDU".equals(bridgeMap.get(j).get("2"))){

                                System.out.println(bridgeMap.get(j).get("1"));
//                            adjacencyList.addEdge(componentName,bridgeMap.get(j).get("1"));
                                if(!componentList.contains(bridgeMap.get(j).get("1"))){
                                    componentList.add(bridgeMap.get(j).get("1"));
                                    getConnections(bridgeMap.get(j).get("1"), bridgeMap);
                                }

                            }
                        }

                    } else if("CROS".equals(bridgeMap.get(i).get("2"))){ // 如果元件类型为CROS

                        //                    找到CROS所在的元件
                        String cmp = bridgeMap.get(i).get("1").substring(0,9);
                        adjacencyList.addEdge(componentName,cmp);
                        if(!componentList.contains(cmp)){
                            componentList.add(cmp);
                            getConnections(cmp, bridgeMap);
                        }

                        if(bridgeMap.get(i).get("9")!=null && bridgeMap.get(i).get("9").contains(";")) {
                            String[] split = bridgeMap.get(i).get("9").split(";");
                            for (int j = 0; j < split.length; j++) {
                                System.out.println(i+": "+split[j]);
                                adjacencyList.addEdge(componentName,split[j]);

                                if(!componentList.contains(split[j])) {
                                    componentList.add(split[j]);
                                    getConnections(split[j], bridgeMap);
                                }
                            }
                        }
                        if(bridgeMap.get(i).get("9")!=null && !bridgeMap.get(i).get("9").contains(";")) {
                            System.out.println(i+": "+bridgeMap.get(i).get("9"));
                            adjacencyList.addEdge(componentName,bridgeMap.get(i).get("9"));
                            if(!componentList.contains(bridgeMap.get(i).get("9"))){
                                componentList.add(bridgeMap.get(i).get("9"));
                                getConnections(bridgeMap.get(i).get("9"), bridgeMap);
                            }
                        }

                        //                    遍历该元件下的三通和四通
                        for (int j = 0; j < cableBuriedIndex; j++) {
                            if(bridgeMap.get(j).get("1").contains(cmp) && !"ELBO".equals(bridgeMap.get(j).get("2")) && !"BEND".equals(bridgeMap.get(j).get("2")) && !"REDU".equals(bridgeMap.get(j).get("2"))){
                                System.out.println(bridgeMap.get(j).get("1"));
                                //                            adjacencyList.addEdge(componentName,bridgeMap.get(j).get("1"));
                                if(!componentList.contains(bridgeMap.get(j).get("1"))){
                                    componentList.add(bridgeMap.get(j).get("1"));
                                    getConnections(bridgeMap.get(j).get("1"), bridgeMap);
                                }
                            }
                        }
                    } else if("ATTA-EMBE".equals(bridgeMap.get(i).get("2"))){ // 如果节点类型为ATTA-EMBE
                        String cmp = bridgeMap.get(i).get("1").substring(0,9); // 获取节点所处元件的名称
                        adjacencyList.addEdge(componentName,cmp);
                        if(!componentList.contains(cmp)){
                            componentList.add(cmp);
                            getConnections(cmp, bridgeMap); // 根据元件名称遍历查找路径
                        }
                    }
                } else if(i >= cableBuriedIndex+2 && i <= cableTrenchIndex-1){
                    if("BRAN".equals(bridgeMap.get(i).get("2"))){ // 如果元件类型为 BRAN
                        if(bridgeMap.get(i).get("8")!=null) {
                            System.out.println(i+": "+bridgeMap.get(i).get("8"));
                            componentList.add(bridgeMap.get(i).get("8"));
                            adjacencyList.addEdge(componentName,bridgeMap.get(i).get("8"));
                            getConnections(bridgeMap.get(i).get("8"), bridgeMap);
                        }
                    }
                } else if(i >= CableShiftIndex+2 && i <= bridgeMap.size() ){
                    if("NOZZ".equals(bridgeMap.get(i).get("2"))){ // 如果元件类型为 NOZZ
                        if(bridgeMap.get(i).get("5")!=null) {
                            System.out.println(i+": "+bridgeMap.get(i).get("5"));
                            componentList.add(bridgeMap.get(i).get("5"));
                            adjacencyList.addEdge(componentName,bridgeMap.get(i).get("5"));
                            getConnections(bridgeMap.get(i).get("5"), bridgeMap);

                            String EQUIName = componentName.substring(0,9);
                            System.out.println(i+": "+EQUIName);
                            componentList.add(EQUIName);
                            adjacencyList.addEdge(componentName,EQUIName);
                            getConnections(EQUIName, bridgeMap);
                        }
                    } else if("EQUI".equals(bridgeMap.get(i).get("2"))){ // 如果元件类型为EQUI
                        for (int j = CableShiftIndex+2; j < bridgeMap.size(); j++) {
                            if(bridgeMap.get(j).get("1").contains(componentName) && !componentList.contains(bridgeMap.get(j).get("1")) && "NOZZ".equals(bridgeMap.get(j).get("2"))){
                                componentList.add(bridgeMap.get(j).get("1"));
                                adjacencyList.addEdge(componentName,bridgeMap.get(j).get("1"));
                                getConnections(bridgeMap.get(j).get("1"), bridgeMap);
                            }
                        }
                    }
                }
            }
        }
    }
}
