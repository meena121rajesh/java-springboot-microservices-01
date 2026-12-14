package com.hotelservice.Hotelservice.services.impl;

import com.hotelservice.Hotelservice.entities.Hotel;
import com.hotelservice.Hotelservice.exceptions.ResourceNotFoundException;
import com.hotelservice.Hotelservice.repositories.HotelRepository;
import com.hotelservice.Hotelservice.services.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class HotelServiceImpl implements HotelService {

    @Autowired
    private HotelRepository hotelRepository;

    @Override
    public Hotel create(Hotel hotel) {
        String hotelId = UUID.randomUUID().toString();
        hotel.setId(hotelId);
        return hotelRepository.save(hotel);
    }

    @Override
    public List<Hotel> getAll() {
        return hotelRepository.findAll();
    }

    @Override
    public Hotel get(String id) {
        return hotelRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Hotel id not found in the database!!"));
    }
}
