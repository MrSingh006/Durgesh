package com.blogApplication.controller;

import com.blogApplication.payload.UserDto;
import com.blogApplication.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/")
    public ResponseEntity<UserDto> createUser(@RequestBody UserDto userDto)
    {
        UserDto savedUser = userService.createUser(userDto);
        return new ResponseEntity<UserDto>(savedUser,HttpStatus.CREATED);
    }

    @PutMapping("/{userId}")
    public ResponseEntity<UserDto> updateUser(@PathVariable("userId") Integer userId,@RequestBody UserDto userDto)
    {
        UserDto updatedUser = userService.updateUser(userId, userDto);
        return new ResponseEntity<UserDto>(updatedUser,HttpStatus.OK);
    }

    @GetMapping("/")
    public ResponseEntity<List<UserDto>> getAllUsers()
    {
        List<UserDto> allUsers = userService.getAllUsers();
        return new ResponseEntity<List<UserDto>>(allUsers,HttpStatus.OK);
    }

    @GetMapping("/byEmail/{email}")
    public ResponseEntity<UserDto> getByEmail(@PathVariable String email)
    {
        UserDto byEmail = userService.getByEmail(email);
        return new ResponseEntity<UserDto>(byEmail,HttpStatus.OK);
    }

}
