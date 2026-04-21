package com.example.CarMarket.controller;

import com.example.CarMarket.model.Car;
import com.example.CarMarket.service.CarService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class CarRestController {

    private final CarService service;

    public CarRestController(CarService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("cars", service.getAll());
        model.addAttribute("car", new Car());
        return "index";
    }

    @PostMapping("/add")
    public String addCar(@ModelAttribute Car car) {
        service.save(car);
        return "redirect:/";
    }
}