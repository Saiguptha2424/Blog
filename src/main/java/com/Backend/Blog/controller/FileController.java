package com.Backend.Blog.controller;

import com.Backend.Blog.payloads.FileResponse;
import com.Backend.Blog.service.FileService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
@Slf4j
@RestController
@RequestMapping("/blog")
public class FileController {
    @Autowired(required = true)
    private FileService fileService;
    @Value("${project.image}")
    private String path;
    @PostMapping("/file/upload")
    public ResponseEntity<FileResponse> uploadImage(@RequestParam MultipartFile image) throws IOException {
        String fileName = null;
        try{
             fileName= fileService.uploadImage(path,image);
        }catch (IOException e){
            e.printStackTrace();
            return new ResponseEntity<>(new FileResponse(null,"error in uploading image"),HttpStatus.INTERNAL_SERVER_ERROR);
        }
        log.info("successfully uploaded in {}",path);
        return ResponseEntity.ok(new FileResponse(fileName,"image uploaded successfully"));

    }
}
