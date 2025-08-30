package com.lcwd.user.services.userservices.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lcwd.user.services.userservices.entities.User;

public interface UserRepo extends JpaRepository<User,String> {

    
     
}
