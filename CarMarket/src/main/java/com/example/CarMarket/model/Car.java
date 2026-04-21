package com.example.CarMarket.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Car {

    @Id
    @GeneratedValue
    private Long id;

    @NotBlank(message = "Model is required")
    private String model;

    @Min(value = 1000, message = "Price must be > 1000")
    private int price;

    @ManyToOne
    private User user;

    public Long getId() { return id; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public int getPrice() { return price; }
    public void setPrice(int price) { this.price = price; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}