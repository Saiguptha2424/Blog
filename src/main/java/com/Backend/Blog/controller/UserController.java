package com.Backend.Blog.controller;

import com.Backend.Blog.payloads.UserDto;
import com.Backend.Blog.service.UserService;
import com.Backend.Blog.utils.JWTService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("blog/users/api")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<UserDto> createUser(@RequestBody @Valid UserDto userDto){
        userDto.setRole("USER");
        UserDto userDto1=userService.createUser(userDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(userDto1);

    }
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/register/admin")
    public ResponseEntity<UserDto> createAdminUser(@RequestBody UserDto userDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.createAdminUser(userDto));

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

    @Autowired
    private JWTService jwtService;

    @GetMapping("/validate-token")
    public ResponseEntity<?> validateToken(@RequestHeader("Authorization") String authHeader) {
        try {
            if (authHeader != null && authHeader.startsWith("Bearer ")) {
                String token = authHeader.substring(7);
                String username = jwtService.extractUserName(token);
                return ResponseEntity.ok("Token valid for user: " + username);
            }
            return ResponseEntity.badRequest().body("Invalid Authorization header");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Token validation failed: " + e.getMessage());
        }
    }
}
