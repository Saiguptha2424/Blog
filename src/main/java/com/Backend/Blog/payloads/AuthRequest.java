package com.Backend.Blog.payloads;

import lombok.Data;

@Data
public class AuthRequest {
    private String userName;
    private String password;
}
