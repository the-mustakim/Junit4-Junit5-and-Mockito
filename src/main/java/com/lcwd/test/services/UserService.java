package com.lcwd.test.services;

import com.lcwd.test.repository.UserRepository;

public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository repository) {
        this.userRepository = repository;
    }

    public String getUserGreeting(int id){
        String username = userRepository.findUsernameById(id);
        if(username==null){
            return "User not found";
        }
        return "Hello, " + username + "!";
    }



}
