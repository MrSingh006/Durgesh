package com.blogApplication.controller;

import com.blogApplication.dto.ResponseDto;
import com.blogApplication.dto.UsersDto;
import com.blogApplication.service.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping(value = "/users",produces = {MediaType.APPLICATION_JSON_VALUE})
public class UsersController {

    private UserService userService;

    @PostMapping("/")
    public ResponseEntity<UsersDto> createUser(@Valid @RequestBody UsersDto usersDto)
    {
        UsersDto createdUser = userService.createUser(usersDto);
        return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsersDto> getSingleUser(@PathVariable(name = "id") Integer id)
    {
        UsersDto singleUser = userService.getSingleUser(id);
        return new ResponseEntity<>(singleUser, HttpStatus.OK);
    }

    @GetMapping("/")
    public ResponseEntity<List<UsersDto>> getAllUsers()
    {
        List<UsersDto> allUsers = userService.getAllUsers();
        return new ResponseEntity<>(allUsers, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UsersDto> updateUser(@PathVariable(name = "id") Integer id, @Valid @RequestBody UsersDto usersDto)
    {
        UsersDto updatedUser = userService.updateUser(usersDto, id);
        return new ResponseEntity<>(updatedUser, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseDto> deleteUser(@PathVariable(name = "id") Integer id)
    {
        userService.deleteUser(id);
        return new ResponseEntity<>(new ResponseDto("User Deleted Successfully"), HttpStatus.OK);
    }

}
