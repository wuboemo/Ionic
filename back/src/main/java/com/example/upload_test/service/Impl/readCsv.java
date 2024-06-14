package com.example.upload_test.service.Impl;

import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.util.*;

public class readCsv {

    // 以行为单位读取csv文件为Hash Map
    public static LinkedHashMap<String, String> readCsvLine(String line) {
        LinkedHashMap<String, String> map = new LinkedHashMap<String, String>();
        if (line.length() > 0) {
            String[] params = line.split(",");
            int i = 1;
            for (String data : params) {
                map.put(i++ + "", data);
            }
        }
        return map;
    }

    // 读取csv文件为Hash Map列表
    public static List<LinkedHashMap<String, String>> readfile(MultipartFile multipartFile) {
        List<LinkedHashMap<String, String>> dataList = new ArrayList<LinkedHashMap<String, String>>();
        BufferedReader br = null;
        InputStreamReader isr = null;
        String filename = multipartFile.getOriginalFilename();
        String suffix = filename.substring(filename.lastIndexOf("."));
        try {
//            File file = new File(pathname);
            if (multipartFile.getSize() != 0 && suffix.equals(".csv")) {
                InputStream inputStream = multipartFile.getInputStream();
                isr = new InputStreamReader(inputStream, "UTF-8");
                br = new BufferedReader(isr);
                String line = "";
                while ((line = br.readLine()) != null) {
                    dataList.add(readCsvLine(line));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            try {
                isr.close();
                br.close();
                return dataList;
            } catch (IOException e) {
                e.printStackTrace();
                return null;
            }
        }
    }

}

