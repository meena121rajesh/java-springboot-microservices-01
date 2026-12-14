package com.DJavaMicroservices.Java_Microservices.services;

import com.DJavaMicroservices.Java_Microservices.entities.User;

import java.util.List;

public interface UserService {

    // User Operations
    User saveUser(User user);

    List<User> getAllUsers();

    User getUser(String userId);

    // Todo delete, update

}
