package com.blogApplication.service.impl;

import com.blogApplication.mapper.UserMapper;
import com.blogApplication.dto.UsersDto;
import com.blogApplication.entities.Users;
import com.blogApplication.exceptions.ResourceNotFoundException;
import com.blogApplication.repositories.UserRepository;
import com.blogApplication.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {

    private UserRepository userRepository;

    @Override
    public UsersDto createUser(UsersDto usersDto)
    {
        Users users = UserMapper.dtoToUser(usersDto);
        Users savedUser = userRepository.save(users);
        return UserMapper.userToDto(savedUser);
    }

    @Override
    public UsersDto getSingleUser(int id) {
        Users singleUser = this.userRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("User","Id",String.valueOf(id)));
        return UserMapper.userToDto(singleUser);
    }

    @Override
    public List<UsersDto> getAllUsers() {
        List<Users> allUsers = this.userRepository.findAll();
        List<UsersDto> userDtoList = allUsers.stream()
                .map(UserMapper::userToDto)
                .collect(Collectors.toList());
        return userDtoList;
    }

    @Override
    public UsersDto updateUser(UsersDto usersDto, int id) {

        Users singleUser = this.userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", "ID", String.valueOf(id)));
        singleUser.setName(usersDto.getName());
        singleUser.setEmail(usersDto.getEmail());
        singleUser.setPassword(usersDto.getPassword());
        singleUser.setAbout(usersDto.getAbout());

        Users updatedUser = this.userRepository.save(singleUser);
        return UserMapper.userToDto(updatedUser);
    }

    @Override
    public void deleteUser(int id) {

        Users singleUser = this.userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", "ID", String.valueOf(id)));
        this.userRepository.delete(singleUser);

    }
}
