package com.lcwd.user.services.userservices.entities;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Rating {

    private String ratingId;
    private String userId;
    private String hotelId;
    private String rating;
    private String feedback;
    
    private Hotel hotel;
    
}
