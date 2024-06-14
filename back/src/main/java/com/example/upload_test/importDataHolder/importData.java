package com.example.upload_test.importDataHolder;

import com.example.upload_test.domain.Cable;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

public class importData {

    private static List<LinkedHashMap<String, String>> dataList = new ArrayList<>();
    private static List<Cable> cable = new ArrayList<>();
    private static double plot = 1;
    private static double margin = 0;

    private importData(){}

    public static void setCsv(List<LinkedHashMap<String, String>> d){
        dataList = d;
    }

    public static List<LinkedHashMap<String, String>> getCsv(){
        if (dataList == null){
            dataList = new ArrayList<>();
        }
        return dataList;
    }

    public static List<Cable> getCable() {
        if (cable == null){
            cable = new ArrayList<>();
        }
        return cable;
    }

    public static void setCable(List<Cable> cable) {
        importData.cable = cable;
    }

        public static double getPlot() {
        return plot;
    }

    public static void setPlot(double plot) {
        importData.plot = plot;
    }

    public static double getMargin() {
        return margin;
    }

    public static void setMargin(double margin) {
        importData.margin = margin;
    }
}
