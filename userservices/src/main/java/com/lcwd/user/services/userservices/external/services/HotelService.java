package com.lcwd.user.services.userservices.external.services;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.lcwd.user.services.userservices.entities.Hotel;


@FeignClient(name="HOTELSERVICES")// does not to implementing an service thats why we are using a feign client 
public interface HotelService {

   @GetMapping("/hotels/{hotelId}")
   Hotel getHotel (@PathVariable("hotelId") String hotelId);
    
}
