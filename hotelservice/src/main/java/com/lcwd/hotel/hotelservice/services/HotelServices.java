package com.lcwd.hotel.hotelservice.services;

import java.util.List;

import com.lcwd.hotel.hotelservice.entities.Hotel;

public interface HotelServices {

    // create 
    Hotel create (Hotel hotel);

    //get all
    List<Hotel> getAll();

    //get single
    Hotel get (String id);

    
}
