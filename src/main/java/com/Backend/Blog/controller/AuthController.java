package com.Backend.Blog.controller;

import com.Backend.Blog.payloads.AuthRequest;
import com.Backend.Blog.utils.JWTService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/blog")
public class AuthController {
    @Autowired
    JWTService jwtUtil;
    @Autowired
    AuthenticationManager authenticationManager;
    @PostMapping("/login")
    public String generateToken(@RequestBody AuthRequest authRequest){

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(authRequest.getUserName(), authRequest.getPassword()));
        if (authentication.isAuthenticated()){
            UserDetails userDetails =(UserDetails) authentication.getPrincipal();
            return jwtUtil.generateToken(authRequest.getUserName());
        }
        return "failure";
    }
}
