package com.codewith.firstApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.codewith.firstApp.entity.FoodItems;

@Repository // Boa prática: adiciona a anotação de componente do Spring
public interface FoodItemRepositoy extends JpaRepository<FoodItems, Long> {
    
}
