package com.example.upload_test.domain;
// 元件之间桥架（边）的对象参数
public class Edge {
    private String tailName; // 元件名
    private double weight;
    private Edge next; // 下一条边对象
    private int width;
    private int height;
    private double ratio; // 边的弯曲半径极值
    private double area = 0;
    private double currentlength = 0;
    private double currentheight = 0;

    public String getTailName() {
        return tailName;
    }

    public void setTailName(String tailName) {
        this.tailName = tailName;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public Edge getNext() {
        return next;
    }

    public void setNext(Edge next) {
        this.next = next;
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

    public double getArea() {
        return area;
    }

    public void setArea(double area) {
        this.area = area;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public double getCurrentlength() {
        return currentlength;
    }

    public void setCurrentlength(double currentlength) {
        this.currentlength = currentlength;
    }

    public double getCurrentheight() {
        return currentheight;
    }

    public void setCurrentheight(double currentheight) {
        this.currentheight = currentheight;
    }

    public Edge(){
    }
}
