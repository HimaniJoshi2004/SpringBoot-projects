package com.himaniprojects.usedcars.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.himaniprojects.usedcars.entities.UsedCar;
import com.himaniprojects.usedcars.repositories.UsedCarsRepo;

@Service
public class UsedCarServices {
	
@Autowired
 private UsedCarsRepo carsRepo;

public String addNewCar(UsedCar car)
{
	carsRepo.save(car);
	return"succes";
	
}
public List<UsedCar> getAllCars() {
    return carsRepo.findAll();
 
}
}
