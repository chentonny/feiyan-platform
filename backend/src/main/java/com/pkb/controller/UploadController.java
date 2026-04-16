package com.pkb.controller;

import com.pkb.common.Result;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.*;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/upload")
@CrossOrigin
public class UploadController {
    
    @Value("${file.upload-path}")
    private String uploadPath;
    
    @PostMapping("/image")
    public Result<Map<String, String>> uploadImage(@RequestParam("file") MultipartFile file) {
        return uploadFile(file, "images");
    }
    
    @PostMapping("/video")
    public Result<Map<String, String>> uploadVideo(@RequestParam("file") MultipartFile file) {
        return uploadFile(file, "videos");
    }
    
    @PostMapping("/remote-image")
    public Result<Map<String, String>> uploadRemoteImage(@RequestBody Map<String, String> params) {
        String imageUrl = params.get("url");
        if (imageUrl == null || imageUrl.isEmpty()) {
            return Result.error("图片URL不能为空");
        }
        
        try {
            URL url = new URL(imageUrl);
            String contentType = url.openConnection().getContentType();
            
            String extension = ".jpg";
            if (contentType != null) {
                if (contentType.contains("png")) extension = ".png";
                else if (contentType.contains("gif")) extension = ".gif";
                else if (contentType.contains("webp")) extension = ".webp";
            }
            
            String newFilename = UUID.randomUUID().toString() + extension;
            String dirPath = uploadPath + "images";
            File dir = new File(dirPath);
            if (!dir.exists()) {
                dir.mkdirs();
            }
            
            String filePath = dirPath + File.separator + newFilename;
            
            try (InputStream in = url.openStream();
                 FileOutputStream out = new FileOutputStream(filePath)) {
                byte[] buffer = new byte[4096];
                int bytesRead;
                while ((bytesRead = in.read(buffer)) != -1) {
                    out.write(buffer, 0, bytesRead);
                }
            }
            
            Map<String, String> data = new HashMap<>();
            data.put("url", "/uploads/images/" + newFilename);
            data.put("filename", newFilename);
            return Result.success(data);
        } catch (Exception e) {
            return Result.error("远程图片下载失败: " + e.getMessage());
        }
    }
    
    private Result<Map<String, String>> uploadFile(MultipartFile file, String subDir) {
        if (file.isEmpty()) {
            return Result.error("文件不能为空");
        }
        
        try {
            String originalFilename = file.getOriginalFilename();
            String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
            String newFilename = UUID.randomUUID().toString() + extension;
            
            String dirPath = uploadPath + subDir;
            File dir = new File(dirPath);
            if (!dir.exists()) {
                dir.mkdirs();
            }
            
            String filePath = dirPath + File.separator + newFilename;
            file.transferTo(new File(filePath));
            
            Map<String, String> data = new HashMap<>();
            data.put("url", "/uploads/" + subDir + "/" + newFilename);
            data.put("filename", newFilename);
            return Result.success(data);
        } catch (IOException e) {
            return Result.error("文件上传失败: " + e.getMessage());
        }
    }
}
