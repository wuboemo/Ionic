package com.example.upload_test.service.Impl;

import com.example.upload_test.domain.Edge;
import com.example.upload_test.domain.Vertex;
import com.example.upload_test.importDataHolder.importData;
import com.example.upload_test.service.Impl.readCsv;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;

public class Adjacency_list {
    // 构建邻接表
    public List<Vertex> vertexList = new LinkedList<>(); // 存储表内元件的队列
    public int verNum = 0; // 表内元件个数
    public HashMap<String, Vertex> bridge = new HashMap<>();
    public List<Vertex> text = new LinkedList<>();

    public Adjacency_list(List<LinkedHashMap<String, String>> dataList) {
        //邻接表元件数据读取录入
//            List<LinkedHashMap<String, String>> dataList = importData.getCsv();
//            TestCsv.update(dataList);
        for (int a = 0; a < dataList.size(); a++) {
            Vertex v = new Vertex();

            v.setVertexName(dataList.get(a).get("1"));  // 设置顶点名称
            // 如果类型为EQUI或名称中包含T或类型不等于BRAN或类型不等于ATTA或类型不等于TEXT或集合中不包含键为5的元素
            if (dataList.get(a).get("2").equals("EQUI") || (dataList.get(a).get("1").contains("T")
                    && !dataList.get(a).get("2").equals("BRAN")) && !dataList.get(a).get("2").equals("ATTA")
                    && !dataList.get(a).get("2").equals("TEXT") || !dataList.get(a).containsKey("5")) {
                continue;
            }
            //去掉竖井的EQUI


            v.setCompType(dataList.get(a).get("2")); // 设置节点类型
            if (!"".equals(dataList.get(a).get("3"))){
                v.setWidth(CleanCsv.returnSize(dataList.get(a).get("3"), "width"));
            }
            if (!"".equals(dataList.get(a).get("3"))){
                v.setHeight(CleanCsv.returnSize(dataList.get(a).get("3"), "height"));
            }

            v.setType(dataList.get(a).get("6"));
//            v.setStartRatio(Integer.parseInt(dataList.get(a).get("7")));


            if (dataList.get(a).get("5").isEmpty() && v.getCompType().equals("TEXT")) { // 如果键为5的值不为空且顶点的节点类型等于TEXT,就将该顶点加入顶点集合中
                text.add(v);
                continue;
            } else { // 否则设置顶点连接
                v.setConnect(dataList.get(a).get("5").split(";"));
            }

            if (!v.getCompType().equals("TEXT")) { // 如果顶点类型不等于TEXT，设置坐标
                if(! "".equals(dataList.get(a).get("4").split(";")[0]) && ! "".equals(dataList.get(a).get("4").split(";")[1]) && ! "".equals(dataList.get(a).get("4").split(";")[2])){
                    v.setN(Double.parseDouble(dataList.get(a).get("4").split(";")[0]));
                    v.setE(Double.parseDouble(dataList.get(a).get("4").split(";")[1]));
                    v.setU(Double.parseDouble(dataList.get(a).get("4").split(";")[2]));
                }

            } else if (v.getVertexName().contains("T")) {
                if (! "".equals(dataList.get(a).get("4"))){
                    v.setN(Double.parseDouble(dataList.get(a).get("4")));
                }
            }


            if (dataList.get(a).get("1").contains("T") && dataList.get(a).get("2").equals("TEXT")) { // 如果名称包含T，类型等于TEXT
                v.setSingle(dataList.get(a).get("8")); // 设置顶带你的单双层
            }

            if (v.getVertexName().contains("S") && v.getCompType().equals("NOZZ")) {
                v.setSingle(dataList.get(a).get("8"));
            }

            vertexList.add(v);

        }

        verNum = vertexList.size();

//        for(int s = 0; s < verNum; s++){
//            if(vertexList.get(s).getVertexName().equals("=16432/202268B")){
//                System.out.println(Arrays.toString(vertexList.get(s).getConnect()));
//            }
//        }

//        根据元件连接关系构成元件之间的桥架， 形成完整的带连接关系的邻接表
        for (int i = 0; i < verNum; i++) {
            String preName = vertexList.get(i).getVertexName();
            for (String folName : vertexList.get(i).getConnect()) {
                Vertex preV = getVertex(preName); // 根据元件名称得到元件
                Vertex folV = getVertex(folName);
                //判断元件是否在邻接表中存在连接关系
                if (preV == null || folV == null) {
                    System.out.println("输入错误，输入了不存在的顶点！请重新输入" + folName);
                    i--;
                    continue;
                }

                //根据元件连接关系构造元件之间的桥架并附加限制条件
                Edge edge1 = new Edge();
                edge1.setTailName(folName); // 设置边的元件名
                edge1.setWeight(count(preV, folV)); // 设置边的权重（长度）
                edge1.setRatio(Math.min(preV.getStartRatio(), folV.getStartRatio())); // 设置容积率
                edge1.setWidth(Math.min(preV.getWidth(), folV.getWidth())); // 设置宽度
                edge1.setHeight(Math.min(preV.getHeight(), folV.getHeight())); // 设置高度
//                edge1.setArea(edge1.getWidth()*edge1.getWeight());

                //将边加入到节点的链表中去
                edge1.setNext(preV.getFirstEdge());
                preV.setFirstEdge(edge1);
            }
        }
    }

    //根据元件名称得到元件
    public Vertex getVertex(String verName) {
        for (int i = 0; i < verNum; i++) {
            if (vertexList.get(i).getVertexName().equals(verName)) {
                return vertexList.get(i);
            }
        }
        return null;
    }

    //计算两个元件之间的距离
    public double count(Vertex a, Vertex b) {
        double x = a.getE() - b.getE();
        double y = a.getN() - b.getN();
        double z = a.getU() - b.getU();
        return Math.sqrt(x * x + y * y + z * z);
    }
}
