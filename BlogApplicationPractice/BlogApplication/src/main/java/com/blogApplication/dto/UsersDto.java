package com.blogApplication.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Component;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UsersDto {

    @NotEmpty
    @Size(min = 2,message = "name must be min 2 characters")
    private String name;

    @Email
    private String email;

    @NotEmpty
    @Size(min = 3,max = 15,message = "Password must be min 3 and max 15 character long")
    private String password;

    @NotEmpty
    private String about;
}
