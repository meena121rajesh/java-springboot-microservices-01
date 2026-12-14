package com.hotelservice.Hotelservice.services;

import com.hotelservice.Hotelservice.entities.Hotel;

import java.util.List;

public interface HotelService {

    // Create
    Hotel create(Hotel hotel);

    // get all hotels
    List<Hotel> getAll();

    // Get single hotel
    Hotel get(String id);
}
