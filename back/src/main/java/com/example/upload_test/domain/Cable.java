package com.example.upload_test.domain;

import com.alibaba.excel.annotation.ExcelProperty;

public class Cable {

    @ExcelProperty("siNo")
    private String siNo;

    @ExcelProperty("Tag")
    private String tag;

    @ExcelProperty("From")
    private String from;

    @ExcelProperty("To")
    private String to;

    @ExcelProperty("Type")
    private String type;

    @ExcelProperty("Size")
    private String size;

    @ExcelProperty("Length")
    private String length;

    @ExcelProperty("Routing")
    private String routing;

    public Cable(String siNo, String tag, String from, String to, String type, String size, String length, String routing) {
        this.siNo = siNo;
        this.tag = tag;
        this.from = from;
        this.to = to;
        this.type = type;
        this.size = size;
        this.length = length;
        this.routing = routing;
    }

    public String getSiNo() {
        return siNo;
    }

    public void setSiNo(String siNo) {
        this.siNo = siNo;
    }

    public String getTag() {
        return tag;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }

    public String getFrom() {
        return from;
    }

    public void setFrom(String from) {
        this.from = from;
    }

    public String getTo() {
        return to;
    }

    public void setTo(String to) {
        this.to = to;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getLength() {
        return length;
    }

    public void setLength(String length) {
        this.length = length;
    }

    public String getRouting() {
        return routing;
    }

    public void setRouting(String routing) {
        this.routing = routing;
    }

    @Override
    public String toString() {
        return "CableData{" +
                "siNo='" + siNo + '\'' +
                ", tag='" + tag + '\'' +
                ", from='" + from + '\'' +
                ", to='" + to + '\'' +
                ", type='" + type + '\'' +
                ", size='" + size + '\'' +
                ", length='" + length + '\'' +
                ", routing='" + routing + '\'' +
                '}';
    }
}

