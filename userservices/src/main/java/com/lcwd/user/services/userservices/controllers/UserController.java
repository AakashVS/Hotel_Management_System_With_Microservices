package com.lcwd.user.services.userservices.controllers;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lcwd.user.services.userservices.Services.UserService;
import com.lcwd.user.services.userservices.entities.User;

import io.github.resilience4j.ratelimiter.annotation.RateLimiter;

@RestController
@RequestMapping("/users")
public class UserController {
    

    @Autowired
     private UserService userService;

      private Logger logger = LoggerFactory.getLogger(UserController.class);

    //create 
    @PreAuthorize("hasAuthority('Admin')")
    @PostMapping
       public ResponseEntity<User> createUser(@RequestBody User user){
        User user1 = userService.saveUser(user);
       return ResponseEntity.status(HttpStatus.CREATED).body(user1);

    }

    //single user get
    // int retryCount=1;
    @PreAuthorize("hasAuthority('SCOPE_internal')")
    @GetMapping("/{userId}")
    //@CircuitBreaker(name = "ratingHotelBreaker",fallbackMethod = "ratingHotelFallback")
   // @Retry(name ="ratingHotelService",fallbackMethod = "ratingHotelFallback")
    @RateLimiter(name="userRateLimiter",fallbackMethod = "ratingHotelFallback" )
     public ResponseEntity<User> getSingleUser (@PathVariable String userId){
        //  logger.info("Retry count:{}",retryCount);
        //   retryCount++;
         logger.info("Request received for userId: {}", userId);

          User user =  userService.getUser(userId);
          return ResponseEntity.ok(user);
     }

     // Creating fallback method for circuit breaker
    public ResponseEntity<User> ratingHotelFallback(String userId, Throwable ex) {
    //logger.error("Fallback is executed because service is down", ex);
    logger.warn("RateLimiter fallback executed for userId: {} | Reason: {}", userId, ex.getMessage());
    User user = User.builder()
        .email("demo@gmail.com")
        .name("demo")
        .about("This is a demo user. The actual service is down.")
        .userId("934032")
        .build();

    return new ResponseEntity<>(user, HttpStatus.OK);
}



    // get the all user
    @GetMapping
    public ResponseEntity<List<User>> getAllUser(){
          List<User> allUser = userService.getAllUser();
          return ResponseEntity.ok(allUser);
    }
}

