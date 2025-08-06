package com.neu.tourism.controller;

import com.neu.tourism.utils.AliOssUtils;
import com.neu.tourism.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

@RestController
public class FileUploadController {

    // 注入AliOssUtils实例（由Spring管理）
    @Autowired
    private AliOssUtils aliOssUtils;

    @PostMapping("/upload")
    public R<String> upload(MultipartFile file) throws Exception {
        String originalFileName = file.getOriginalFilename();
        // 生成唯一文件名（避免重复）
        String fileName = UUID.randomUUID().toString() +
                originalFileName.substring(originalFileName.lastIndexOf("."));

        // 调用非静态方法（通过注入的实例）
        String url = aliOssUtils.uploadFile(fileName, file.getInputStream());
        return R.success(url);
    }

    @DeleteMapping("/delete/{fileName}")
    public R<String> deleteByFileName(@PathVariable String fileName) {
        System.out.println("删除的文件为: " + fileName);
        // 调用非静态方法（通过注入的实例）
        Integer code = aliOssUtils.delFile(fileName);
        if (code == 200) {
            return R.success("删除成功");
        } else {
            return R.error("删除失败");
        }
    }
}
