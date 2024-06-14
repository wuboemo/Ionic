package com.example.upload_test.service.Impl;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;

@Service
public class GenerateBridge {
    //            进行分类
    List<LinkedHashMap<String, String>> typeMList = new LinkedList<>();
    List<LinkedHashMap<String, String>> typeLList = new LinkedList<>();
    List<LinkedHashMap<String, String>> typeCList = new LinkedList<>();
    List<LinkedHashMap<String, String>> typeMInCableTray = new LinkedList<>();
    List<LinkedHashMap<String, String>> typeLInCableTray = new LinkedList<>();
    List<LinkedHashMap<String, String>> typeCInCableTray = new LinkedList<>();
    List<LinkedHashMap<String, String>> typeMInCableBuried = new LinkedList<>();
    List<LinkedHashMap<String, String>> typeLInCableBuried = new LinkedList<>();
    List<LinkedHashMap<String, String>> typeCInCableBuried = new LinkedList<>();
    List<LinkedHashMap<String, String>> typeMInCableTrench = new LinkedList<>();
    List<LinkedHashMap<String, String>> typeLInCableTrench = new LinkedList<>();
    List<LinkedHashMap<String, String>> typeCInCableTrench = new LinkedList<>();
    List<LinkedHashMap<String, String>> typeMInCablePipe = new LinkedList<>();
    List<LinkedHashMap<String, String>> typeLInCablePipe = new LinkedList<>();
    List<LinkedHashMap<String, String>> typeCInCablePipe = new LinkedList<>();
    List<LinkedHashMap<String, String>> typeMInCableShift = new LinkedList<>();
    List<LinkedHashMap<String, String>> typeLInCableShift = new LinkedList<>();
    List<LinkedHashMap<String, String>> typeCInCableShift = new LinkedList<>();

    public void getBridge(List<LinkedHashMap<String, String>> bridgeMap){

        int cableTrayIndex = 0;
        int cableBuriedIndex = 0;
        int cableTrenchIndex = 0;
        int CablePipeIndex = 0;
        int CableShiftIndex = 0;
        for (int i = 0; i < bridgeMap.size(); i++) {
            if ("key=Cable tray".equals(bridgeMap.get(i).get("1"))){
                cableTrayIndex = i;
            } else if ("key=Cable buried pipe".equals(bridgeMap.get(i).get("1"))){
                cableBuriedIndex = i;
            } else if ("key=Cable trench".equals(bridgeMap.get(i).get("1"))){
                cableTrenchIndex = i;
            } else if ("key=Cable pipe".equals(bridgeMap.get(i).get("1"))){
                CablePipeIndex = i;
            } else if ("key=Cable shift".equals(bridgeMap.get(i).get("1"))){
                CableShiftIndex = i;
            }
        }

        setCableList(bridgeMap,cableTrayIndex,cableBuriedIndex,"10");

        setCableList(bridgeMap,cableBuriedIndex,cableTrenchIndex,"9");

        setCableList(bridgeMap,cableTrenchIndex,CablePipeIndex,"10");

        setCableList(bridgeMap,CablePipeIndex,CableShiftIndex,"10");

        setCableList(bridgeMap,CableShiftIndex,bridgeMap.size(),"6");

        for (int i = 0; i < typeMList.size(); i++) {
            System.out.println("M类型"+typeMList.get(i));
        }

        for (int i = 0; i < typeLList.size(); i++) {
            System.out.println("L类型"+typeLList.get(i));
        }

        for (int i = 0; i < typeCList.size(); i++) {
            System.out.println("C类型"+typeCList.get(i));
        }

        String filePath = "D:\\工作代码及材料\\2024\\电缆敷设软件（旧）代码和功能设计文档_75620240222160602\\各类型Map结果\\typeC.txt"; // 指定D盘上的文件路径和名称

        try {
            FileWriter fileWriter = new FileWriter(filePath);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);

            bufferedWriter.write(String.valueOf(typeCList));
            System.out.println("数据已成功写入D盘的文件: " + filePath);

        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("写入D盘文件时发生错误: " + e.getMessage());
        }

    }

    private void setCableList(List<LinkedHashMap<String, String>> bridgeMap,int cableTrayIndex, int cableBuriedIndex,String indexStr) {
        String nameStr = "";
        int nameLength = 0;
        StringBuilder type = new StringBuilder();
        for (int i = cableTrayIndex + 2; i < cableBuriedIndex-1; i++){

            if(bridgeMap.get(i).get(indexStr) != null){
                if(bridgeMap.get(i).get(indexStr).contains("M")) {
                    typeMList.add(bridgeMap.get(i));
                    type.append("M");
                }
                if (bridgeMap.get(i).get(indexStr).contains("L")){
                    typeLList.add(bridgeMap.get(i));
                    type.append("L");
                }
                if (bridgeMap.get(i).get(indexStr).contains("C")){
                    typeCList.add(bridgeMap.get(i));
                    type.append("C");
                }
            } else {
                if (type.indexOf("M") != -1){
                    typeMList.add(bridgeMap.get(i));
                }
                if (type.indexOf("L") != -1){
                    typeLList.add(bridgeMap.get(i));
                }
                if (type.indexOf("C") != -1){
                    typeCList.add(bridgeMap.get(i));
                }
            }

            if (bridgeMap.get(i+1).get(indexStr) != null){
                nameStr = "";
                nameLength = 0;
                type.delete(0, type.length());
            }
        }
    }


}
