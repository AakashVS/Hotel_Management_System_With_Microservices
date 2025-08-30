package com.lcwd.user.services.userservices.Services;

import java.util.List;

import com.lcwd.user.services.userservices.entities.User;

public interface UserService {


    //user operation


    //create 
    User saveUser(User user);

    //get all user
    List<User> getAllUser();

    //get single user of given UserId
    User getUser(String userId);
    
   

    
    
}
