package com.example.upload_test.service.Impl;

import com.example.upload_test.domain.Cable;
import com.example.upload_test.domain.Edge;
import com.example.upload_test.domain.Vertex;
import com.example.upload_test.importDataHolder.importData;

import java.util.*;

public class Dijkstra {
    public Adjacency_list adjacencyList;
    public ArrayList<Vertex> unVisited = new ArrayList<>();
    public ArrayList<Vertex> hasVisited = new ArrayList<>();
    public Map<Vertex,Double> distances = new HashMap<>();
    public Map<Vertex,Vertex> paths = new HashMap<>();
    public Cable cable;
    public double plot = 1;
    public int NumOfxAdjacency = 0;

    /**
     * 构建一个初始化各元件距离及路径的方法
     * @param x 起点设备
     * @param y 终点设备
     */
    public void init(Vertex x,Vertex y){
        for(Vertex v: adjacencyList.vertexList){
            distances.put(v, Double.MAX_VALUE);
        }
        distances.replace(x, 0.0);
        //把与x相邻的点的距离求出,并标准初始路径
        if(!adjacencyList.vertexList.contains(x)){
            return;
        }
        for(Edge edge = x.getFirstEdge(); edge!=null; edge=edge.getNext()){
            distances.replace(adjacencyList.getVertex(edge.getTailName()), edge.getWeight());
            paths.put(adjacencyList.getVertex(edge.getTailName()), x);
            NumOfxAdjacency += 1;
        }

        //初始化未知最短路点集合和已知最短路集合
        unVisited.clear();
        hasVisited.clear();
        hasVisited.add(x);
        //其余点为未知
        for(Vertex v: adjacencyList.vertexList){
            if(v != x){
                unVisited.add(v);
            }
        }
    }

    /**
     * Dijkstra路径计算算法
     * @param x 初始点（number）
     * @param y 目的点
     */
    public void Dijkstra_cal(Vertex x,Vertex y) {
        //初始化各元件距离及路径
        init(x, y);
        while (!unVisited.isEmpty()) {
            //求出距离x最短的点
            Vertex number = pickMinInUnvisited(x);
            if (number == null) {
                break;
            }
            //将该点加入到hasvisited集合中，并从未访问集合中去掉
            hasVisited.add(number);
            unVisited.remove(number);
            //对该点（u）为起点,相邻的点为终点的临接点进行松弛操作，更新其他点的当前最短路径
//            System.out.println(number.getVertexName()+ " " + "111");
            relax(number);
        }
    }

    public String getDistance(Vertex x, Vertex y){
        for(Vertex v: adjacencyList.vertexList){
            if(v.equals(y)){
//                System.out.println(x.getVertexName()+"-->"+v.getVertexName()+"距离为"+distances.get(v));
                if(distances.get(v)==Double.MAX_VALUE){
                    return "0";
                }
                return String.valueOf(Math.ceil(distances.get(v))*(1+ importData.getMargin()));
            }
        }
        return "0";
    }

    public String getCablePath(Vertex x, Vertex y) {
        //输出最短路径
        ArrayList<String> path=getPath(x,y);
        if(path.isEmpty()){
            return "No result";
        }
        StringBuilder result = new StringBuilder("");
        for (String p: path) {
            result.append(p);
            if(!p.equals(y.getVertexName())){
                result.append(",");
            }
        }
        return result.toString();
    }

    /**
     * 从未求出最短路径的集合中找到与原点最近的点
     * @param x
     * @return
     */
    public Vertex pickMinInUnvisited(Vertex x){
        Vertex minIndex = null;
        Double min=Double.MAX_VALUE;
        for(Vertex v: adjacencyList.vertexList){
            if(unVisited.contains(v)){
                if(distances.get(v) < min){
                    minIndex = v;
                    min = distances.get(v);
                }
            }
        }
        return minIndex;
    }
    /**
     * 对该点（u）为起点,相邻的点为终点的临接点进行松弛操作，更新其他点的当前最短路径
     * @param u
     */
    public void relax(Vertex u){
        for(Edge edge = u.getFirstEdge(); edge.getNext()!=null; edge=edge.getNext()){
            Vertex v = adjacencyList.getVertex(edge.getTailName());
            //看是否满足distances[v]>distances[u]+w[u][v]
            double value=edge.getWeight();
            if(distances.get(v)>(distances.get(u)+value) && updatePlotRatio(plot, Double.parseDouble(cable.getSize()), edge)){
                distances.replace(v,distances.get(u)+value);

                if(v.getVertexName().contains("S") && u.getVertexName().contains("S") && v.getCompType().equals("NOZZ") && u.getCompType().equals("NOZZ")){
                    Vertex bridge = new Vertex();
                    for (int i = 0; i < adjacencyList.text.size(); i++) {
                        if(adjacencyList.text.get(i).getVertexName().equals(v.getSingle())){
                            bridge = adjacencyList.text.get(i);
                        }
                    }
                    paths.put(v, bridge);
                    paths.put(bridge, u);
                }else {
                    //记录v的最短路径是，前一个节点为u
                    paths.put(v, u);
                }

                //记录v的最短路径是，前一个节点为u
//                paths.put(v, u);
                //下面的edge.setArea和上面的updatePlotRatio可能有问题
                edge.setArea(edge.getArea() + Double.parseDouble(cable.getSize()));
            }
        }
    }

    /**
     * 获取正向的路径信息
     * @param x
     * @param y
     * @return
     */
    public ArrayList<String> getPath(Vertex x, Vertex y){
        ArrayList<String> path=new ArrayList<String>();
        if(paths.size()==NumOfxAdjacency){
            return path;
        }
        if(!paths.containsKey(y)){
            return path;
        }
        while(!y.equals(x)){
            //去掉路径中BRAN名称
//            if(!y.getCompType().equals("BRAN")){
//                path.add(y.getVertexName());
//            }
            path.add(y.getVertexName());
            y=paths.get(y);
        }
        path.add(x.getVertexName());
        //路径倒置,需要反置回来
        Collections.reverse(path);
        return path;
    }

//    /**
//     * 根据采用的路径更新路径上点的限制条件
//     * @param path
//     * @param m
//     */
//    public void update(ArrayList<String> path, Map<String, String> m){
//        for (int i = 1; i < path.size() - 1; i++) {
//            Vertex v = adjacencyList.getVertex(path.get(i));
//            v.setRadius(Integer.parseInt(m.get("Radius")));
//            adjacencyList.vertexList.set(adjacencyList.vertexList.indexOf(path.get(i)), v);
//        }
//    }

    public boolean updatePlotRatio(double plot, double CableSize, Edge e){
        return !((CableSize + e.getArea()) / (e.getWidth() * e.getHeight()) > plot);
    }



    public Dijkstra(Adjacency_list adjacencyList, Cable c) {
        this.adjacencyList = adjacencyList;
        this.cable = c;
    }

    public Dijkstra(Adjacency_list adjacencyList, Cable c, double p) {
        this.adjacencyList = adjacencyList;
        this.cable = c;
        this.plot = p/100;
    }
}
