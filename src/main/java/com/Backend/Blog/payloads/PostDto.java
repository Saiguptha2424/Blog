package com.Backend.Blog.payloads;

import com.Backend.Blog.model.Category;
import com.Backend.Blog.model.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Date;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PostDto {
    private Long postId;
    private String title;
    private String content;
    private String imageName;
    private LocalDate addDate;
    private UserDto user;
    private CategoryDto category;
}
