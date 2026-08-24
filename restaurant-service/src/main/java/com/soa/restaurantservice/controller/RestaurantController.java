package com.soa.restaurantservice.controller;

import com.soa.restaurantservice.model.Restaurant;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class RestaurantController {
    @GetMapping("/restaurants")
    public List<Restaurant> getRestaurants() {
        return List.of(
            new Restaurant(1, "Spice Garden", "Vijayawada"),
            new Restaurant(2, "Urban Tadka", "Hyderabad"),
            new Restaurant(3, "Food Palace", "Bengaluru")
        );
    }
}
