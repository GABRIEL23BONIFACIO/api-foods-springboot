package com.codewith.firstApp.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class FoodItems {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id; // Alterado para Long para alinhar com o JpaRepository<FoodItems, Long>
    private String name;
    private double price; // Corrigido de 'prince' para 'price'

    public FoodItems() {
    }

    public FoodItems(Long id, String name, double price) { // Alterado para Long
        this.id = id;
        this.name = name;
        this.price = price;
    }
    
    public Long getId() { // Alterado para Long
        return id;
    }

    public void setId(Long id) { // Alterado para Long
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() { // Corrigido para getPrice
        return price;
    }

    public void setPrice(double price) { // Corrigido para setPrice
        this.price = price;
    }
}
