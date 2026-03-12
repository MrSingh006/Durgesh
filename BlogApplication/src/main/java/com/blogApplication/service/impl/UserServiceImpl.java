package com.blogApplication.service.impl;

import com.blogApplication.entity.User;
import com.blogApplication.exception.ResourceNotFoundException;
import com.blogApplication.payload.ModelMapper;
import com.blogApplication.payload.UserDto;
import com.blogApplication.repository.UserRepository;
import com.blogApplication.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDto createUser(UserDto userDto) {
        User user = ModelMapper.userDtoToUser(userDto);
        User savedUser = userRepository.save(user);
        return ModelMapper.userToUserDto(savedUser);
    }

    @Override
    public UserDto updateUser(int userId, UserDto userDto) {
        User singleUser = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "Id", String.valueOf(userId)));
        singleUser.setName(userDto.getName());
        singleUser.setEmail(userDto.getEmail());
        singleUser.setPassword(userDto.getPassword());
        singleUser.setAbout(userDto.getAbout());
        User updatedUser = userRepository.save(singleUser);
        return ModelMapper.userToUserDto(updatedUser);
    }

    @Override
    public UserDto getSingleUser(int userId) {
        return null;
    }

    @Override
    public List<UserDto> getAllUsers() {
        List<User> allUsers = userRepository.findAll();
        List<UserDto> dtoList = allUsers.stream()
                .map(ModelMapper::userToUserDto).toList();
        return dtoList;
    }

    @Override
    public void deleteUser(int userId) {

    }

    @Override
    public UserDto getByEmail(String email) {
        User user = userRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("User", "Email", email));
        return ModelMapper.userToUserDto(user);
    }
}
