package com.example.upload_test.controller;

import com.alibaba.excel.EasyExcel;
import com.example.upload_test.domain.Cable;
import com.example.upload_test.importDataHolder.importData;
import com.example.upload_test.service.Impl.Adjacency_list;
import com.example.upload_test.service.Impl.CleanCsv;
import com.example.upload_test.service.Impl.Dijkstra;
import com.example.upload_test.service.Impl.readCsv;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.util.LinkedHashMap;
import java.util.List;

@RequestMapping("/file")
//@RequestMapping("/api/file")
@RestController
public class DownloadController {

    @RequestMapping(value = "downloadExcel")
    public void downloadExcel()throws IOException {
        importData.setCsv(CleanCsv.classify(importData.getCsv()));
        Adjacency_list adjacencyList = new Adjacency_list(importData.getCsv());
//        System.out.println("邻接表为： ");
//        outputGraph(adjacencyList);
        List<Cable> cable = importData.getCable();
        for (Cable c: cable) {
            Dijkstra d = new Dijkstra(adjacencyList, c);
            d.Dijkstra_cal(adjacencyList.getVertex(c.getFrom()), adjacencyList.getVertex(c.getTo()));
            c.setLength(d.getDistance(adjacencyList.getVertex(c.getFrom()), adjacencyList.getVertex(c.getTo())));
            c.setRouting(d.getCablePath(adjacencyList.getVertex(c.getFrom()), adjacencyList.getVertex(c.getTo())));
        }
        ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletResponse response = requestAttributes.getResponse();
        ServletOutputStream out = response.getOutputStream();
        String encoding = new String("电缆敷设计算结果.xlsx".getBytes("utf-8"), "iso-8859-1");
//        ExcelWriter excelWriter = EasyExcel.write(encoding, Cable.class).build();
//        WriteSheet writeSheet = EasyExcel.writerSheet("模板").build();
//        excelWriter.write(importData.getCable(), writeSheet);
        response.setHeader("Content-Disposition", "attachment;filename=" + encoding);
//        excelWriter.finish();
        response.setContentType("multipart/form-data");
        response.setCharacterEncoding("utf-8");
        EasyExcel.write(out, Cable.class).sheet("模板").doWrite(importData.getCable());
        out.flush();
    }
}
