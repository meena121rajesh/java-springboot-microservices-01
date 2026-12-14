package com.hotelservice.Hotelservice.repositories;

import com.hotelservice.Hotelservice.entities.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HotelRepository extends JpaRepository<Hotel, String> {

}
