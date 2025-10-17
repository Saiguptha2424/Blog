package com.Backend.Blog.controller;

import com.Backend.Blog.config.AppConstants;
import com.Backend.Blog.payloads.FileResponse;
import com.Backend.Blog.payloads.PostDto;
import com.Backend.Blog.payloads.PostResponse;
import com.Backend.Blog.service.FileService;
import com.Backend.Blog.service.PostService;
import com.Backend.Blog.service.serviceImpl.FileServiceImpl;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("blog/api")
public class PostController {


    @Autowired
    private PostService postService;
    @Autowired
    private FileServiceImpl fileService;
    @Value("${project.image}")
    private String path;

    @PostMapping("/user/{userId}/category/{categoryId}/posts")
    public ResponseEntity<PostDto> createPost(@RequestBody PostDto postDto,
                                              @PathVariable Integer userId,
                                              @PathVariable Integer categoryId){
        PostDto postDto1=postService.createPost(postDto,userId,categoryId);
        return ResponseEntity.status(HttpStatus.CREATED).body(postDto1);
    }
    @GetMapping("/user/{userId}/posts")
    public ResponseEntity<List<PostDto>> getPostsByUser(@PathVariable Integer userId){
        List<PostDto> postDto=postService.findByUser(userId);
        return ResponseEntity.status(HttpStatus.OK).body(postDto);

    }
    @GetMapping("/category/{categoryId}/posts")
    public ResponseEntity<List<PostDto>> getPostsByCategory(@PathVariable Integer categoryId){
        List<PostDto> postDto=postService.findByCategory(categoryId);
        return ResponseEntity.status(HttpStatus.OK).body(postDto);

    }
    @GetMapping("/posts")
    public ResponseEntity<PostResponse> getAllPosts(
            @RequestParam(value = "pageNumber",defaultValue = AppConstants.PAGE_NUMBER,required = false) Integer pageNumber,
            @RequestParam(value = "pageSize",defaultValue = AppConstants.PAGE_SIZE,required = false) Integer pageSize,
            @RequestParam(value = "sortBy",defaultValue = AppConstants.SORT_BY,required = false) String sortBy){
        PostResponse postResponse  =postService.getAllPosts(pageNumber,pageSize,sortBy);
        return ResponseEntity.status(HttpStatus.OK).body(postResponse);
    }
    @GetMapping("/post/{id}")
    public ResponseEntity<PostDto> getPostById(@PathVariable Integer id){
        return ResponseEntity.status(HttpStatus.OK).body(postService.getPost(id));

    }
    @PutMapping("/post/{id}")
    public ResponseEntity<PostDto> updatePost(@RequestBody PostDto postDto,@PathVariable Integer id){
        PostDto postDto1=postService.updatePost(postDto,id);
        return ResponseEntity.status(HttpStatus.OK).body(postDto1);

    }
    @DeleteMapping("/post/{id}")
    public ResponseEntity<String> deletePost(@PathVariable Integer id){
        postService.deletePost(id);
        return ResponseEntity.status(HttpStatus.OK).body("Deleted successfully");
    }
    @GetMapping("post/search/{keyword}")
    public ResponseEntity<List<PostDto>> search(@PathVariable String keyword){
        List<PostDto> dtos= postService.searchAllPosts(keyword);
        return ResponseEntity.ok(dtos);
    }
    @PostMapping("/post/image/upload/{postId}")
    public ResponseEntity<PostDto> uploadPostImage(@RequestParam MultipartFile file,@PathVariable Integer postId) throws IOException {
        PostDto postDto = postService.getPost(postId);
        String fileName = fileService.uploadImage(path,file);

        postDto.setImageName(fileName);
        PostDto updated = postService.updatePost(postDto,postId);
        return ResponseEntity.ok(updated);
    }



}
