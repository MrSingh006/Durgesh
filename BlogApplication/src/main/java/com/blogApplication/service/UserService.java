package com.blogApplication.service;

import com.blogApplication.payload.UserDto;

import java.util.List;

public interface UserService {
    public UserDto createUser(UserDto userDto);
    public UserDto updateUser(int userId,UserDto userDto);
    public UserDto getSingleUser(int userId);
    public List<UserDto> getAllUsers();
    public void deleteUser(int userId);
    public UserDto getByEmail(String email);
}
