package com.lcwd.user.services.userservices.Services.Impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.lcwd.user.services.userservices.Services.UserService;
import com.lcwd.user.services.userservices.entities.Hotel;
import com.lcwd.user.services.userservices.entities.Rating;
import com.lcwd.user.services.userservices.entities.User;
import com.lcwd.user.services.userservices.exceptions.ResourceNotFoundException;
import com.lcwd.user.services.userservices.external.services.HotelService;
import com.lcwd.user.services.userservices.repository.UserRepo;


@Service
public class UserServiceImpl implements UserService {
    
    @Autowired
    private UserRepo userRepo;

    @Autowired
    public RestTemplate restTemplate;

    @Autowired
    private HotelService hotelService;




    private Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

    @Override
    public User saveUser(User user) {
        //generate unique userId
        String randomUserId = UUID.randomUUID().toString();
        user.setUserId(randomUserId);
        return userRepo.save(user);
    }

    @Override
    public List<User> getAllUser() {
        return userRepo.findAll();
    }

    @Override
    public User getUser(String userId) {
        //get the user from database with the help of user repository
        User user = userRepo.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User with given id is not found on server!! "+ userId ));
       // fetch rating of the above user from Rating Service
       //http://localhost:8082/ratings/users/223a579e-ce4a-4251-bccb-86c51dede578
     
       Rating[]  ratingsOfUser = restTemplate.getForObject("http://RATINGSERVICE/ratings/users/"+ user.getUserId(), Rating[].class);
       logger.info("{} ", ratingsOfUser);

       List<Rating> ratings = Arrays.stream(ratingsOfUser).toList();
       
       List<Rating> ratingList =  ratings.stream().map(rating ->{
        //api call to hotel service to get the hotel
        //http://localhost:8083/hotels/0e07593d-d235-4ad7-99d2-37ac9734af51
       //  ResponseEntity<Hotel> forEntity = restTemplate.getForEntity("http://HOTELSERVICES/hotels/"+ rating.getHotelId(), Hotel.class);
        Hotel hotel = hotelService.getHotel(rating.getHotelId().trim());
       // logger.info("response status code:{}",forEntity.getStatusCode());

        //set the hotel to rating
        rating.setHotel(hotel);
        //return the rating
         return rating;
       }).collect(Collectors.toList());

       user.setRating(ratingList);

        return user;

    }

   
    
}
