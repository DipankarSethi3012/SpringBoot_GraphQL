package com.example.demo.service;

import com.example.demo.helper.ExceptionHandler;
import com.example.demo.modal.User;
import com.example.demo.repo.UserRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepo userRepo;

    public UserService(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    //creating user
    public User createUser(User user) {
        return userRepo.save(user);
    }

    //get all users
    public List<User> getAllUser(){
        return userRepo.findAll();
    }
    //get-user
    public User getUser(Long userId) {
        return userRepo.findById(userId).orElseThrow(ExceptionHandler::throwResourceNotFoundException);
    }

    //delete user
    public boolean deleteUser(Long userId) {
        User user = getUser(userId);
        userRepo.delete(user);
        return true;
    }

    //update user
    public User updateUser(User updatedUser) {
       User user = getUser(updatedUser.getId());
       user.setEmail(updatedUser.getEmail());
       user.setName(updatedUser.getName());
       user.setMobileNumber(updatedUser.getMobileNumber());
       return createUser(user);
    }
}
