package com.codewith.firstApp.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codewith.firstApp.entity.FoodItems;
import com.codewith.firstApp.repository.FoodItemRepositoy;

@RestController
@RequestMapping("/api/foods")
@SuppressWarnings("null") // Oculta os avisos chatos de Null Type Safety da IDE
public class FoodItemController {

    private final FoodItemRepositoy foodItemRepositoy;

    public FoodItemController(FoodItemRepositoy foodItemRepositoy) {
        this.foodItemRepositoy = foodItemRepositoy;
    }

    // Get all food items (Read)
    @GetMapping
    public List<FoodItems> getallFoodItems() {
        return foodItemRepositoy.findAll();
    }

    // Post a food item (Create)
    @PostMapping
    public FoodItems creaFoodItems(@RequestBody FoodItems foodItem) {
        return foodItemRepositoy.save(foodItem);
    }

    // Get food item by id (Read)   
    @GetMapping("/{id}")
    public FoodItems getfFoodItemsById(@PathVariable Long id) {
        return foodItemRepositoy.findById(id).orElse(null);
    }

    // Update food item by id (Update)
    @PutMapping("/{id}")
    public FoodItems updaFoodItems(@PathVariable Long id, @RequestBody FoodItems foodItemDetails) {
        FoodItems foodItem = foodItemRepositoy.findById(id).orElse(null);
        
        if (foodItem != null) {
            foodItem.setName(foodItemDetails.getName());
            foodItem.setPrice(foodItemDetails.getPrice());
            return foodItemRepositoy.save(foodItem);
        }
        return null;
    }

    // Delete food item by id (Delete)
    @DeleteMapping("/{id}")
    public void deleteFoodItem(@PathVariable Long id) {
        foodItemRepositoy.deleteById(id);
    }
}

