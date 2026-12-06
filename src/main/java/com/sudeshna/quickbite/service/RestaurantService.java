package com.sudeshna.quickbite.service;

import com.sudeshna.quickbite.entity.Restaurants;
import com.sudeshna.quickbite.repository.RestaurantRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RestaurantService {
        //define the variable
        private final RestaurantRepository restaurantRepository;

        //Initialize the variable
        public RestaurantService( RestaurantRepository restaurantRepository) {

            this.restaurantRepository = restaurantRepository;
        }

        //add restaurant method and saves restaurant object inside db
        public Restaurants addRestaurant( Restaurants restaurant) {

            return restaurantRepository.save(restaurant);
        }

        //get all restaurants method

        public List<Restaurants> getAllRestaurants() {
            return restaurantRepository.findAll();
        }

        //find by id
        public Restaurants getRestaurantById(Long id) {

            return restaurantRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException(
                                    "Restaurant not found"
                    ));
        }

        //update

        public Restaurants updateRestaurant(Long id, Restaurants updateRestaurants){
            Restaurants res = restaurantRepository.findById(id)
                            .orElseThrow(() -> new RuntimeException ("not found"));

            res.setName(updateRestaurants.getName());
            res.setAddress(updateRestaurants.getAddress());
            res.setDescription(updateRestaurants.getDescription());
            res.setPhone_number(updateRestaurants.getPhone_number());

            return restaurantRepository.save(updateRestaurants);
        }

        //delete by id

    public String deleteRestaurant(Long id) {

        Restaurants restaurant =
                restaurantRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Restaurant not found"
                                ));

        restaurantRepository.delete(restaurant);

        return "Restaurant deleted successfully";
    }
}
