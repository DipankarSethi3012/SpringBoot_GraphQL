package com.example.demo.controller;

import com.example.demo.modal.User;
import com.example.demo.service.UserService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController

public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    //create user
    @MutationMapping(name = "createUser")
    public User createUser(@Argument String name, @Argument String email, @Argument String mobileNumber){
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setMobileNumber(mobileNumber);
        return userService.createUser(user);
    }
    @QueryMapping(name = "getUsers")
    public List<User> getAllUsers(){
        return userService.getAllUser();
    }

    @QueryMapping
    public User getUser(@Argument Long userID) {
        return userService.getUser(userID);
    }

    @MutationMapping
    public Boolean deleteUser(@Argument Long userId) {
        return userService.deleteUser(userId);
    }
}
