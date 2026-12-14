package com.Ratings.Ratingservice.services;

import com.Ratings.Ratingservice.entities.Ratings;

import java.util.List;

public interface RatingService {

    // create rating
    Ratings create(Ratings ratings);

    // get all rating
    List<Ratings> getRatings();

    // get all by user-id
    List<Ratings> getRatingByUserId(String userId);

    // get all by hotels
    List<Ratings> getRatingByHotelId(String hotelId);
}
