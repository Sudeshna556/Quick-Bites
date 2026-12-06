package com.sudeshna.quickbite.repository;

import com.sudeshna.quickbite.entity.Restaurants;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RestaurantRepository extends JpaRepository<Restaurants, Long> {

//find all restaurant
    
}
