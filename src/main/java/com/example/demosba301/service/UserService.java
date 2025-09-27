package com.example.demosba301.service;

import com.example.demosba301.entity.User;

import java.util.List;

public interface UserService {
    public User findByUsername(String username);
    public User addUser(User user);
    public User updateUser(User user);
    public void deleteUser(int userId);
    public User getUserById(int userId);
    public List<User> getUsers();
}
