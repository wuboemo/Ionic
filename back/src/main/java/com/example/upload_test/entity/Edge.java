package com.example.upload_test.entity;

public class Edge {
    private String cmpName; // 元件名
    private Edge next; // 下一条边对象

    public String getCmpName() {
        return cmpName;
    }

    public void setCmpName(String cmpName) {
        this.cmpName = cmpName;
    }

    public Edge getNext() {
        return next;
    }

    public void setNext(Edge next) {
        this.next = next;
    }

    @Override
    public String toString() {
        return "Edge{" +
                "cmpName='" + cmpName + '\'' +
                ", next=" + next +
                '}';
    }
}
