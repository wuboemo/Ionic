package com.example.upload_test.service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

public class SaveFile {

    @Autowired
    private static JdbcTemplate jdbcTemplate;

    public static Object saveFile(MultipartFile file) throws FileNotFoundException {
        if (file.isEmpty()){
            return "未选择文件";
        }
        String filename = file.getOriginalFilename(); //获取上传文件原来的名称
//        File path = new File(ResourceUtils.getURL("classpath:").getPath());
        String filePath = System.getProperty("user.dir") + "/file/";

        File temp = new File(filePath);
        if (!temp.exists()){
            temp.mkdirs();
        }

        File localFile = new File(filePath+filename);
        try {
            file.transferTo(localFile); //把上传的文件保存至本地
            String sql = "insert into test1 (name, Address) VALUES (?, ?)";
            jdbcTemplate.update(sql, filename, filePath + filename);
            System.out.println(file.getOriginalFilename()+" 上传成功");
        }catch (IOException e){
            e.printStackTrace();
            return "上传失败";
        }

        return "ok";
    }
}


