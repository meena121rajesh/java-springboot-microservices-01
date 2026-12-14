package com.Ratings.Ratingservice.services.impl;

import com.Ratings.Ratingservice.entities.Ratings;
import com.Ratings.Ratingservice.repository.RatingRepository;
import com.Ratings.Ratingservice.services.RatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RatingServieImpl implements RatingService {

    @Autowired
    private RatingRepository ratingRepository;

    @Override
    public Ratings create(Ratings ratings) {
        return ratingRepository.save(ratings);
    }

    @Override
    public List<Ratings> getRatings() {
        return ratingRepository.findAll();
    }

    @Override
    public List<Ratings> getRatingByUserId(String userId) {
        return ratingRepository.findByUserId(userId);
    }

    @Override
    public List<Ratings> getRatingByHotelId(String hotelId) {
        return ratingRepository.findByHotelId(hotelId);
    }
}
