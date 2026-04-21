package com.example.CarMarket.service;

import com.example.CarMarket.model.Car;
import com.example.CarMarket.repository.CarRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CarService {

    private final CarRepository repo;

    public CarService(CarRepository repo) {
        this.repo = repo;
    }

    public List<Car> getAll() {
        return repo.findAll();
    }

    public void save(Car car) {
        repo.save(car);
    }
}