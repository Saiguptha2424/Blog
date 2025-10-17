package com.Backend.Blog.service;

import com.Backend.Blog.payloads.UserDto;

import java.util.List;

public interface UserService {
    UserDto createUser(UserDto userDto);
    UserDto updateUser(UserDto userDto,int id);
    UserDto getUserById(int id);
    List<UserDto> getAllUsers();
    void deleteUser(int id);
    UserDto createAdminUser(UserDto userDto);
}
