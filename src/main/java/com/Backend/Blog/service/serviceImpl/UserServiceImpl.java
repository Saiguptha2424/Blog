package com.Backend.Blog.service.serviceImpl;

import com.Backend.Blog.exceptions.ResourceNotFoundException;
import com.Backend.Blog.model.User;
import com.Backend.Blog.payloads.UserDto;
import com.Backend.Blog.repository.UserRepository;
import com.Backend.Blog.service.UserService;
import com.fasterxml.jackson.core.PrettyPrinter;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;
    @Autowired
    ModelMapper modelMapper;
    @Override
    public UserDto createUser(UserDto userDto) {
        User user=new User();
        user.setPassword(bCryptPasswordEncoder.encode(userDto.getPassword()));
        user.setUserName(userDto.getUserName());
        user.setRole("USER");
        user.setEmail(userDto.getEmail());
        user.setAbout(userDto.getAbout());
        user.setName(userDto.getName());
        User user1=userRepository.save(user);
        UserDto savedUser=entityToDto(user1);
        return savedUser;
    }
    @Override
    public UserDto createAdminUser(UserDto userDto) {
        User user=new User();
        user.setPassword(bCryptPasswordEncoder.encode(userDto.getPassword()));
        user.setUserName(userDto.getUserName());
        user.setRole("ADMIN");
        user.setEmail(userDto.getEmail());
        user.setAbout(userDto.getAbout());
        user.setName(userDto.getName());
        User user1=userRepository.save(user);
        UserDto savedUser=entityToDto(user1);
        return savedUser;
    }

    @Override
    public UserDto updateUser(UserDto userDto, int id) {
        User user1=userRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("user","id",id));
        user1.setAbout(userDto.getAbout());
        user1.setName(userDto.getName());
        user1.setEmail(userDto.getEmail());
        user1.setPassword(userDto.getPassword());
        User updatedUser=userRepository.save(user1);
        UserDto userDto1=entityToDto(updatedUser);
        return userDto1;
    }

    @Override
    public UserDto getUserById(int id) {
        User user=userRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("user","id",id));
        UserDto userDto=entityToDto(user);
        return userDto;
    }

    @Override
    public List<UserDto> getAllUsers() {
        List<User> user=userRepository.findAll();
        List<UserDto> dto=user.stream().map(this::entityToDto).collect(Collectors.toList());
        return dto;
    }

    @Override
    public void deleteUser(int id) {
        User user=userRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("user","id",id));

        userRepository.delete(user);

    }

    public User dtoToEntity(UserDto userDto){
        User user=modelMapper.map(userDto,User.class);
        return user;
    }

    public UserDto entityToDto(User user){
        UserDto userDto=modelMapper.map(user,UserDto.class);
        return userDto;
    }
}
