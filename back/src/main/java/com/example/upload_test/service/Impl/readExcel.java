package com.example.upload_test.service.Impl;

import com.example.upload_test.domain.Cable;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static javax.swing.UIManager.getString;

public class readExcel {
    public static List<Cable> readE(MultipartFile multipartFile) throws Exception {

        if (multipartFile.isEmpty()){
            return null;
        }

        String filePath = System.getProperty("user.dir") + "/file/";

        File temp = new File(filePath);
        if (!temp.exists()){
            temp.mkdirs();
        }

        InputStream inputStream = multipartFile.getInputStream();
//        List<Map<String, String>> file = excelToList(inputStream, "20210511");
        List<Cable> file = excelToList(inputStream);
        return file;
    }

    public static List<Cable> excelToList(InputStream inputStream) throws IOException {

        //定义工作簿
        XSSFWorkbook xssfWorkbook = null;
        try {
            xssfWorkbook = new XSSFWorkbook(inputStream);
        } catch (Exception e) {
            System.out.println("Excel data file cannot be found!");
        }

        //定义工作表
        XSSFSheet xssfSheet;
//        if (sheetName.equals("")) {
            // 默认取第一个子表
            xssfSheet = xssfWorkbook.getSheetAt(0);
//        } else {
//            xssfSheet = xssfWorkbook.getSheet(sheetName);
//        }

//        List<Map<String, String>> list = new ArrayList<Map<String, String>>();
        List<Cable> list = new ArrayList<Cable>();

        //定义行
        //默认第一行为标题行，index = 0
        XSSFRow titleRow = xssfSheet.getRow(0);

        //循环取每行的数据
        for (int rowIndex = 1; rowIndex < xssfSheet.getPhysicalNumberOfRows(); rowIndex++) {
            XSSFRow xssfRow = xssfSheet.getRow(rowIndex);
            if (xssfRow == null) {
                continue;
            }

            Map<String, String> map = new LinkedHashMap<String, String>();
            //循环取每个单元格(cell)的数据
            for (int cellIndex = 0; cellIndex < xssfRow.getPhysicalNumberOfCells(); cellIndex++) {
                XSSFCell titleCell = titleRow.getCell(cellIndex);
                XSSFCell xssfCell = xssfRow.getCell(cellIndex);
                map.put(getString(titleCell), getString(xssfCell));

            }
//            Cable cable = new Cable(map.get("SI. NO."),map.get("CABLE TAG"), map.get("From "), map.get("To "),
//                    map.get("Cable Type"), map.get("Cable size"), map.get("LENGTH (m) "), map.get("ROUTING "));

            Cable cable = new Cable(map.get("SI. NO."),map.get("CABLE TAG"), map.get("From-Equipment KKS"), map.get("To-Equipment KKS"),
                    map.get("Cable Type"), map.get("Cable size"), map.get("LENGTH (m) "), map.get("ROUTING "));

            list.add(cable);
        }
        return list;
    }

    /**
     * Excel单元格格式鉴定，如果不是String格式则转换为String格式
     * @param xssfCell
     * @return
     */
    public static String getString(XSSFCell xssfCell) {
        if (xssfCell == null) {
            return "";
        }
        if (xssfCell.getCellType() == CellType.NUMERIC) {
            return String.valueOf(xssfCell.getNumericCellValue());
        } else if (xssfCell.getCellType() == CellType.BOOLEAN) {
            return String.valueOf(xssfCell.getBooleanCellValue());
        } else if (xssfCell.getCellType() == CellType.FORMULA){
            return "=" + String.valueOf(xssfCell.getCellFormula());
        } else {
            return xssfCell.getStringCellValue();
        }
    }
}
