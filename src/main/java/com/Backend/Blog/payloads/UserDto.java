package com.Backend.Blog.payloads;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDto {

    @NotEmpty
    @Size(min = 3,message = "enter atleast 3 characters")
    private String name;
    @Email(message = "Enter valid email")
    private String email;
    @NotEmpty
    @Size(min = 3,max = 10,message = "characters must be with in 3 and 8")
    private String password;
    private String userName;
    @Size(min = 6,max = 50,message = "characters must be with in 6 and 50")
    private String about;

    private String role;
}
