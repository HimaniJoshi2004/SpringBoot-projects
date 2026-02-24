package com.himaniprojects.usedcars.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.himaniprojects.usedcars.entities.UsedCar;
import com.himaniprojects.usedcars.services.UsedCarServices;

@RestController
@RequestMapping("/api")
public class CarRestController {

    @Autowired
    private UsedCarServices carServices;

    @GetMapping("/cars")
    public List<UsedCar> getAllCars() {
        return carServices.getAllCars();
    }
}