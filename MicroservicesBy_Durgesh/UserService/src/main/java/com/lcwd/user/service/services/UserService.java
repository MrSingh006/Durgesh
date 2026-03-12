package com.lcwd.user.service.services;

import com.lcwd.user.service.entities.User;

import java.util.List;

public interface UserService {

    public User createUser(User user);
    public User updateUser(String userId, User user);
    public User getSingleUser(String userId);
    public List<User> getAllUsers();
    public void deleteUser(String userId);
}
