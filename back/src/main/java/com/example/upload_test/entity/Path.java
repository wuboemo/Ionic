package com.example.upload_test.entity;

import java.util.List;

public class Path {
    private String node;
    private List<String> path;
    List<String> nodeList; // 此集合用于存储路径中所经过的所有节点
    String id; // 主键id
    boolean isMultiple; // 判断起点和终点是否是相邻节点，如果是相邻节点就将isMultiple的值置为false,如果不是相邻节点就置为true
    double distance; // 路径的长度
    String randomUUID; // 随机ID
    List<List<String>> childList; // 子集集合

    public Path() {
    }

    public Path(List<String> pathList, double distance) {
        this.nodeList = pathList;
        this.distance = distance;
    }

    public Path(List<String> nodeList, boolean isMultiple, double distance) {
        this.nodeList = nodeList;
        this.isMultiple = isMultiple;
        this.distance = distance;
    }

    public Path(List<String> nodeList, boolean isMultiple, double distance, String randomUUID) {
        this.nodeList = nodeList;
        this.isMultiple = isMultiple;
        this.distance = distance;
        this.randomUUID = randomUUID;
    }

    public Path(List<String> nodeList, String id, boolean isMultiple, double distance, String randomUUID) {
        this.nodeList = nodeList;
        this.id = id;
        this.isMultiple = isMultiple;
        this.distance = distance;
        this.randomUUID = randomUUID;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNode() {
        return node;
    }

    public void setNode(String node) {
        this.node = node;
    }

    public List<List<String>> getChildList() {
        return childList;
    }

    public void setChildList(List<List<String>> childList) {
        this.childList = childList;
    }

    public List<String> getPath() {
        return path;
    }

    public void setPath(List<String> path) {
        this.path = path;
    }

    public boolean getMultiple() {
        return isMultiple;
    }

    public void setMultiple(boolean multiple) {
        isMultiple = multiple;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public List<String> getNodeList() {
        return nodeList;
    }

    public void setNodeList(List<String> nodeList) {
        this.nodeList = nodeList;
    }

    public String getRandomUUID() {
        return randomUUID;
    }

    public void setRandomUUID(String randomUUID) {
        this.randomUUID = randomUUID;
    }

//    @Override
//    public String toString() {
//        return "Path{" +
//                "nodeList=" + nodeList +
//                ", id='" + id + '\'' +
//                ", isMultiple=" + isMultiple +
//                ", distance=" + distance +
//                ", randomUUID='" + randomUUID + '\'' +
//                '}';
//    }

    @Override
    public String toString() {
        return "Path{" +

                "nodeList=" + nodeList +
                ", randomUUID='" + randomUUID + '\'' +
                ", childList=" + childList +
                '}';
    }
}
