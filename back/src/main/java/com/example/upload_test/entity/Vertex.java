package com.example.upload_test.entity;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

public class Vertex {
    private String vertexName;
    private String type;
    private String nodePoint; // 节点坐标
    private Integer layer; // 顶点在邻接表中的层级
    public List<Vertex> connections;

    public Vertex(String name) {
        this.vertexName = name;
        this.connections = new ArrayList<>();
    }

    public Vertex(String name, String type, String nodePoint) {
        this.vertexName = name;
        this.type = type;
        this.nodePoint = nodePoint;
        this.connections = new ArrayList<>();
    }


    public String getVertexName() {
        return vertexName;
    }

    public void setVertexName(String vertexName) {
        this.vertexName = vertexName;
    }

    public String getType() { // 新增的getType方法
        return type;
    }

    public String getNodePoint() {
        return nodePoint;
    }

    public void setNodePoint(String nodePoint) {
        this.nodePoint = nodePoint;
    }

    public void setType(String type) { // 新增的setType方法
        this.type = type;
    }

    public Integer getLayer() {
        return layer;
    }

    public void setLayer(Integer layer) {
        this.layer = layer;
    }

    public List<Vertex> getConnections() {
        return connections;
    }

    public void setConnections(List<Vertex> connections) {
        this.connections = connections;
    }

    public void addConnection(Vertex vertex) {
        this.connections.add(vertex);
    }

    public void removeDuplicates() {
        this.connections = connections.stream()
                .filter(Objects::nonNull) // 过滤掉null值
                .distinct()
                .collect(Collectors.toList());
    }

//    @Override
//    public boolean equals(Object o) {
//        if (this == o) return true;
//        if (o == null || getClass() != o.getClass()) return false;
//        Vertex vertex = (Vertex) o;
//        return vertexName.equals(vertex.vertexName) &&
//                type.equals(vertex.type); // 添加了对type的比较
//    }
//
//    @Override
//    public int hashCode() {
//        return Objects.hash(vertexName, type); // 添加type到hashCode的计算中
//    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Vertex vertex = (Vertex) o;
        return vertexName.equals(vertex.vertexName) ; // 添加了对type的比较
    }

    @Override
    public int hashCode() {
        return Objects.hash(vertexName); // 添加type到hashCode的计算中
    }

//    @Override
//    public String toString() {
//        removeDuplicates();
//        return "Vertex{" +
//                "vertexName='" + vertexName + '\'' +
//                '}';
//    }

//
//    @Override
//    public String toString() {
//        removeDuplicates();
//        return "Vertex{" +
//                "vertexName='" + vertexName + '\'' +
//                ", type='" + type + '\'' +
//                '}';
//    }


    @Override
    public String toString() {
        removeDuplicates();
        return "Vertex{" +
                "vertexName='" + vertexName + '\'' +
                ", type='" + type + '\'' +
                ", layer=" + layer +
                '}';
    }
}
