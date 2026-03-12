package com.blogApplication.service;

import com.blogApplication.dto.UsersDto;

import java.util.List;

public interface UserService {

    UsersDto createUser(UsersDto usersDto);
    UsersDto getSingleUser(int id);
    List<UsersDto> getAllUsers();
    UsersDto updateUser(UsersDto usersDto, int id);
    void deleteUser(int id);
}
