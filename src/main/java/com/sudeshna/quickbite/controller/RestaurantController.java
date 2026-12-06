package com.sudeshna.quickbite.controller;


import com.sudeshna.quickbite.entity.Restaurants;
import com.sudeshna.quickbite.service.RestaurantService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/restaurants")
public class RestaurantController {
    //The controller should only call service methods.

    //create a service class variable
    private final RestaurantService restaurantService;


    public RestaurantController(RestaurantService restaurantService) {
        this.restaurantService = restaurantService;
    }

    //create api end point
    @PostMapping
    public Restaurants addRestaurant(
            @Valid @RequestBody Restaurants restaurant) {

        return restaurantService.addRestaurant(restaurant);
    }

    @GetMapping
    public List<Restaurants> getAllRestaurants() {

        return restaurantService.getAllRestaurants();
    }

    @GetMapping("/{id}")
    public Restaurants getRestaurantById(
            @PathVariable Long id) {

        return restaurantService
                .getRestaurantById(id);
    }

    //UPDATE restaurants
    @PutMapping("/{id}")
    public Restaurants updateRestaurantBtId(@PathVariable Long id, @RequestBody Restaurants restaurant){

        return restaurantService.updateRestaurant(id, restaurant);


    }

    //delete

    @DeleteMapping("/{id}")
    public String deleteRestaurant(
            @PathVariable Long id) {

        return restaurantService
                .deleteRestaurant(id);
    }

}
