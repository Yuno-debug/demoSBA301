package com.example.demosba301.service;

import com.example.demosba301.entity.Role;
import com.example.demosba301.entity.User;
import com.example.demosba301.repository.RoleRepository;
import com.example.demosba301.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService{

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Override
    public User findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    @Override
    public User addUser(User user) {
       User existingUser = userRepository.findByUsername(user.getUsername());
       Role role = roleRepository.findById(user.getRole().getRoleId()).get();
       if (existingUser != null){
           return existingUser;
       }
       return userRepository.save(user);
    }

    @Override
    public User updateUser(User user) {
        User oldUser = userRepository.findById(user.getUserId()).orElse(null);
        if(oldUser != null){
            oldUser.setUsername(user.getUsername());
            oldUser.setPassword(user.getPassword());
            oldUser.setRole(user.getRole());
        }
        return userRepository.save(user);
    }

    @Override
    public void deleteUser(int userId) {
        userRepository.deleteById(userId);
    }

    @Override
    public User getUserById(int userId) {
        userRepository.getById(userId);
        return null;
    }

    @Override
    public List<User> getUsers() {
        return List.of();
    }
}
