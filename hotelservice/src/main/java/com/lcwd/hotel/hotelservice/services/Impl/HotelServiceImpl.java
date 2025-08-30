package com.lcwd.hotel.hotelservice.services.Impl;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lcwd.hotel.hotelservice.entities.Hotel;
import com.lcwd.hotel.hotelservice.exception.ResourceNotFoundException;
import com.lcwd.hotel.hotelservice.repositories.HotelRepo;
import com.lcwd.hotel.hotelservice.services.HotelServices;


@Service
public class HotelServiceImpl  implements HotelServices{


    @Autowired
    private HotelRepo hotelRepo;

    @Override
    public Hotel create(Hotel hotel) {
        String hotelId = UUID.randomUUID().toString();
        hotel.setId(hotelId);
        return hotelRepo.save(hotel);
    }

    @Override
    public List<Hotel> getAll() {
      return hotelRepo.findAll();
    }

    @Override
    public Hotel get(String id) {
       return hotelRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("hotel with given id is not found :"+ id) );
    }
    
}
