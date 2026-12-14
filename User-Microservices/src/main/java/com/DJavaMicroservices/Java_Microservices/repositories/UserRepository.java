package com.DJavaMicroservices.Java_Microservices.repositories;

import com.DJavaMicroservices.Java_Microservices.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, String> {
}
