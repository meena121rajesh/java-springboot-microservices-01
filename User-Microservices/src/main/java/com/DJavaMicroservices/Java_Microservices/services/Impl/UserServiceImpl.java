package com.DJavaMicroservices.Java_Microservices.services.Impl;

import com.DJavaMicroservices.Java_Microservices.entities.Hotel;
import com.DJavaMicroservices.Java_Microservices.entities.Ratings;
import com.DJavaMicroservices.Java_Microservices.entities.User;
import com.DJavaMicroservices.Java_Microservices.exceptions.ResourceNotFoundException;
import com.DJavaMicroservices.Java_Microservices.external.services.HotelService;
import com.DJavaMicroservices.Java_Microservices.repositories.UserRepository;
import com.DJavaMicroservices.Java_Microservices.services.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collector;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private HotelService hotelService;

    private Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

    @Override
    public User saveUser(User user) {
        String randomUserId = UUID.randomUUID().toString();
        user.setUserId(randomUserId);
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User getUser(String userId) {

        // Get user from database with the help of user repository
        User user = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User not found with given Id on the server !!"));

        // Fetch rating of the above user from the rating service
        Ratings[] ratingsOfUser = restTemplate.getForObject("http://RATING-SERVICE/ratings/users/"+user.getUserId(), Ratings[].class);
        logger.info("{} ", ratingsOfUser);

        List<Ratings> ratings = Arrays.stream(ratingsOfUser).toList();

        List<Ratings> ratingsList = ratings.stream().map(rating -> {
            // API Call to hotel service to get the hotel
            // http://localhost:8082/hotels/dd0ab712-7a18-4da5-a56d-167e29104600
//            ResponseEntity<Hotel> forEntity = restTemplate.getForEntity("http://HOTEL-SERVICE/hotels/"+rating.getHotelId(), Hotel.class);
//            Hotel hotel = forEntity.getBody();

            Hotel hotel = hotelService.getHotel(rating.getHotelId());
           // logger.info("Response status code {} : ", forEntity.getStatusCode());

            // set the hotel to rating
            rating.setHotel(hotel);

            // return the rating
            return rating;

        }).collect(Collectors.toList());

        user.setRatings(ratingsList);
        return user;
    }
}
