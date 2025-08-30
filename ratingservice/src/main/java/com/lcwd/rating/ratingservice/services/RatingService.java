package com.lcwd.rating.ratingservice.services;

import java.util.List;

import com.lcwd.rating.ratingservice.entities.Rating;

public interface RatingService {

    //create
    Rating create (Rating rating);

    // get all ratings
    List<Rating> getRatings();

    //get all by UserId
    List<Rating> getRatingByUserId(String userId);

    //get all by hotel 
    List<Rating> getRatingByHotelId(String hotelId);


    
}

