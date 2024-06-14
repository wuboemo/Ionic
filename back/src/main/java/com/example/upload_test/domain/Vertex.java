package com.example.upload_test.domain;

public class Vertex {

    private String vertexName;
    private Edge firstEdge=new Edge();
    private int width = 0;
    private int height = 0;
    private double N = 0;
    private double E = 0;
    private double U = 0;
    private String[] connect;                  //连接关系
    private String CompType;                   //节点类型
    private String type;                      //电缆类型
    private int startRatio = 100;               //容积率
    private String single;                     //单双层


    public String getVertexName() {
        return vertexName;
    }

    public void setVertexName(String vertexName) {
        this.vertexName = vertexName;
    }

    public Edge getFirstEdge() {
        return firstEdge;
    }

    public void setFirstEdge(Edge firstEdge) {
        this.firstEdge = firstEdge;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public double getN() {
        return N;
    }

    public void setN(double n) {
        N = n;
    }

    public double getE() {
        return E;
    }

    public void setE(double e) {
        E = e;
    }

    public double getU() {
        return U;
    }

    public void setU(double u) {
        U = u;
    }

    public String[] getConnect() {
        return connect;
    }

    public void setConnect(String[] connect) {
        this.connect = connect;
    }

    public String getCompType() {
        return CompType;
    }

    public void setCompType(String CompType) {
        this.CompType = CompType;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getStartRatio() {
        return startRatio;
    }

    public void setStartRatio(int startRatio) {
        this.startRatio = startRatio;
    }

    public String getSingle() {
        return single;
    }

    public void setSingle(String single) {
        this.single = single;
    }

    public Vertex(){}
}

