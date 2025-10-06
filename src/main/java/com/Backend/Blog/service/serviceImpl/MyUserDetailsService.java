package com.Backend.Blog.service.serviceImpl;

import com.Backend.Blog.config.MyUserDetails;
import com.Backend.Blog.model.User;
import com.Backend.Blog.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

public class MyUserDetailsService implements UserDetailsService {
    @Autowired
    private UserRepository userRepository;


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUserName(username).orElseThrow(()->new RuntimeException("username not found"));
        return new MyUserDetails(user);
    }
}
