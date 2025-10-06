package com.Backend.Blog.service;

import com.Backend.Blog.model.Post;
import com.Backend.Blog.payloads.PostDto;
import com.Backend.Blog.payloads.PostResponse;

import java.util.List;

public interface PostService {

    PostDto createPost(PostDto postDto,int userId,int categoryId);

    PostDto updatePost(PostDto postDto,int id);

    PostDto getPost(int id);

    PostResponse getAllPosts(Integer pageNumber, Integer pageSize,String sortBy );

    void deletePost(int id);

    List<PostDto> findByCategory(int categoryId);

    List<PostDto> findByUser(int userId);

    List<PostDto> searchAllPosts(String keyword);
}
