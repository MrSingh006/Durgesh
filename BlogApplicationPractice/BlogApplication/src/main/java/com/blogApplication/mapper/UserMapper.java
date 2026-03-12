package com.blogApplication.mapper;

import com.blogApplication.dto.UsersDto;
import com.blogApplication.entities.Users;


public class UserMapper {

    public static UsersDto userToDto(Users users)
    {
        UsersDto usersDto = new UsersDto();
        usersDto.setName(users.getName());
        usersDto.setEmail(users.getEmail());
        usersDto.setPassword(users.getPassword());
        usersDto.setAbout(users.getAbout());
        return usersDto;
    }

    public static Users dtoToUser(UsersDto usersDto)
    {
        Users users = new Users();
        users.setName(usersDto.getName());
        users.setEmail(usersDto.getEmail());
        users.setPassword(usersDto.getPassword());
        users.setAbout(usersDto.getAbout());
        return users;
    }
}
