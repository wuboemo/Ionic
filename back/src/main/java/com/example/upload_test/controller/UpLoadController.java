package com.example.upload_test.controller;

import com.example.upload_test.domain.Cable;
import com.example.upload_test.importDataHolder.importData;
import com.example.upload_test.service.Impl.*;
import org.apache.commons.lang3.math.NumberUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.ImportAutoConfiguration;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.LinkedHashMap;
import java.util.List;

@RestController
public class UpLoadController {
    @Autowired
    private GenerateBridge generateBridge;
    @Autowired
    private GetAllPath getAllPath;
    @Autowired
    private GetAllPath2 getAllPath2;
    @Autowired
    private GetAllPath3 getAllPath3;
    @Autowired
    private GetAllPath4 getAllPath4;

    @PostMapping("/uploadExcel")
    public Object upload(@RequestParam("file")MultipartFile file) throws Exception {
        importData.setCable(readExcel.readE(file));
        return "ok";
    }

    @PostMapping("/uploadCsv")
    public Object uploadCsv(@RequestParam("file")MultipartFile file) {
        importData.setCsv(readCsv.readfile(file));
        List<LinkedHashMap<String, String>> bridgeInfoList = importData.getCsv();

//        generateBridge.getBridge(bridgeInfoList);
//        long time1 = System.currentTimeMillis();
//        getAllPath.getAllPath(bridgeInfoList);
//        long time2 = System.currentTimeMillis();
//        System.out.println("时间"+(time2 - time1));
//        getAllPath2.getAllPath(bridgeInfoList);

//        获取电缆清册中的数据
        List<Cable> cableList = importData.getCable();

        //获得系统的时间，单位为毫秒
        long time1 = System.currentTimeMillis();
        getAllPath3.getAllPath(bridgeInfoList, cableList);
        long time2 = System.currentTimeMillis();
        System.out.println("耗时："+(time2-time1));
        return "ok";
    }

    @GetMapping("/getPlot")
    public String getRatio(@RequestParam("plotinput") String plotinput){
        if(!NumberUtils.isParsable(plotinput)){
            return "no";
        }
        importData.setPlot(Double.parseDouble(plotinput)/100);
        System.out.println(plotinput);
        return "ok";
    }

    @GetMapping("/getMargin")
    public String getMargin(@RequestParam("margininput") String margininput){
        if(!NumberUtils.isParsable(margininput)){
            return "no";
        }
        importData.setMargin(Double.parseDouble(margininput)/100);
        return "ok";
    }

//    @PostMapping("/uploadCsv")
//    public Object uploadCsv(@RequestParam("file")MultipartFile file) throws Exception {
//        importData.setCsv(readCsv.readfile(file));
////        readCsv.update(importData.getCsv());
////        Adjacency_list adjacencyList = new Adjacency_list(importData.getCsv());
//////        System.out.println("邻接表为： ");
//////        outputGraph(adjacencyList);
////        List<Cable> cable = importData.getCable();
////        for (Cable c: cable) {
////            Dijkstra d = new Dijkstra(adjacencyList, c);
////            d.Dijkstra_cal(adjacencyList.getVertex(c.getFrom()), adjacencyList.getVertex(c.getTo()));
////            c.setLength(d.getDistance(adjacencyList.getVertex(c.getFrom()), adjacencyList.getVertex(c.getTo())));
////            c.setRouting(d.getCablePath(adjacencyList.getVertex(c.getFrom()), adjacencyList.getVertex(c.getTo())));
////        }
////        d.Dijkstra_cal(adjacencyList.getVertex("=16432/202332"), adjacencyList.getVertex("=16432/201419"));
////        System.out.println(d.getDistance(adjacencyList.getVertex("=16432/202332"), adjacencyList.getVertex("=16432/201419")));
////        System.out.println(d.getCablePath(adjacencyList.getVertex("=16432/202332"), adjacencyList.getVertex("=16432/201419")));
//        return "ok";
//    }
}
