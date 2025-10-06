package com.Backend.Blog.service.serviceImpl;

import com.Backend.Blog.exceptions.ResourceNotFoundException;
import com.Backend.Blog.model.Category;
import com.Backend.Blog.model.Post;
import com.Backend.Blog.model.User;
import com.Backend.Blog.payloads.PostDto;
import com.Backend.Blog.payloads.PostResponse;
import com.Backend.Blog.repository.CategoryRepository;
import com.Backend.Blog.repository.PostRepository;
import com.Backend.Blog.repository.UserRepository;
import com.Backend.Blog.service.PostService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PostServiceImpl implements PostService {
    @Autowired
    private PostRepository postRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private CategoryRepository categoryRepository;
    @Autowired
    private ModelMapper modelMapper;


    @Override
    public PostDto createPost(PostDto postDto,int userId,int categoryId) {
        User user = userRepository.findById(userId).orElseThrow(()->new ResourceNotFoundException("user","userId",userId));
        Category category=categoryRepository.findById(categoryId).orElseThrow(()->new ResourceNotFoundException("category","categoryId",categoryId));
        Post post=modelMapper.map(postDto,Post.class);
        post.setImageName("default.png");
        post.setAddDate(LocalDate.now());
        post.setUser(user);
        post.setCategory(category);

        Post newPost=postRepository.save(post);
        return modelMapper.map(newPost,PostDto.class);
    }

    @Override
    public PostDto updatePost(PostDto postDto, int id) {
        Post post=postRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("post","id",id));
        post.setTitle(postDto.getTitle());
        post.setContent(postDto.getContent());
        post.setImageName(postDto.getImageName());
        Post savePost=postRepository.save(post);
        PostDto dto=modelMapper.map(savePost,PostDto.class);
        return dto;

    }

    @Override
    public PostDto getPost(int id) {
        Post post=postRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("post","id",id));
        PostDto postDto=modelMapper.map(post,PostDto.class);

        return postDto;
    }

    @Override
    public PostResponse getAllPosts(Integer pageNumber, Integer pageSize,String sortBy) {
        Pageable p = PageRequest.of(pageNumber,pageSize, Sort.by(sortBy).descending());
        Page<Post> pagePost= postRepository.findAll(p);
        List<Post> post=pagePost.getContent();
        List<PostDto> postDtos=post.stream().map((posts)->modelMapper.map(posts,PostDto.class)).collect(Collectors.toList());
        PostResponse postResponse = new PostResponse();
        postResponse.setContent(postDtos);
        postResponse.setPageNumber(pagePost.getNumber());
        postResponse.setPageSize(pagePost.getSize());
        postResponse.setTotalPages(pagePost.getTotalPages());
        postResponse.setTotalElements(pagePost.getTotalElements());
        postResponse.setLastPage(pagePost.isLast());
        return postResponse;

    }

    @Override
    public void deletePost(int id) {
        Post post=postRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("post","id",id));
        postRepository.delete(post);

    }

    @Override
    public List<PostDto> findByCategory(int categoryId) {
        Category category=categoryRepository.findById(categoryId).orElseThrow(()->new ResourceNotFoundException("Category","categoryId",categoryId));
        List<Post> posts=postRepository.findByCategory(category);
        List<PostDto> postDtos=posts.stream().map((post)->modelMapper.map(post,PostDto.class)).collect(Collectors.toList());
        return postDtos;
    }

    @Override
    public List<PostDto> findByUser(int userId) {
        User user=userRepository.findById(userId).orElseThrow(()->new ResourceNotFoundException("user","userId",userId));
        List<Post> posts=postRepository.findByUser(user);
        List<PostDto> postDtos=posts.stream().map((post)->modelMapper.map(post,PostDto.class)).collect(Collectors.toList());
        return postDtos;

    }

    @Override
    public List<PostDto> searchAllPosts(String keyword) {
        List<Post> posts = postRepository.searchByTitle("%"+keyword+"%");
        List<PostDto> postDtos = posts.stream().map((post)->this.modelMapper.map(post,PostDto.class)).collect(Collectors.toList());
        return postDtos;
    }


}
