package com.Backend.Blog.controller;

import com.Backend.Blog.payloads.UserDto;
import com.Backend.Blog.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users/api")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<UserDto> createUser(@RequestBody @Valid UserDto userDto){
        UserDto userDto1=userService.createUser(userDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(userDto1);

    }
    @PutMapping("/{id}")
    public ResponseEntity<UserDto> updateUser(@RequestBody @Valid UserDto userDto, @PathVariable int id){
        UserDto userDto1=userService.updateUser(userDto,id);
        return ResponseEntity.status(HttpStatus.OK).body(userDto1);

    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable int id){
        userService.deleteUser(id);
        return ResponseEntity.status(HttpStatus.OK).body("Deleted successfully");
    }
    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUser(@PathVariable int id){
        UserDto userDto=userService.getUserById(id);
        return ResponseEntity.status(HttpStatus.OK).body(userDto);
    }
    @GetMapping("/")
    public ResponseEntity<List<UserDto>> getAllUsers(){
        List<UserDto> userDtos=userService.getAllUsers();
        return ResponseEntity.ok(userDtos);
    }
}
