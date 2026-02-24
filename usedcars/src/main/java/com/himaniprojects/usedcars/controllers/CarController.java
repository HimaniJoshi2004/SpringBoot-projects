package com.himaniprojects.usedcars.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.himaniprojects.usedcars.entities.UsedCar;
import com.himaniprojects.usedcars.services.UsedCarServices;

@Controller
public class CarController {

    @Autowired
    private UsedCarServices carServices;

    // Home page
    @GetMapping("/")
    public String homePage() {
        return "index";
    }

    // Login
    @PostMapping("/login")
    public String login(String username, String password) {
        if (username.equals("himani") && password.equals("spider"))
            return "AdminPanel.jsp";   // Dashboard
        else
            return "LoginFailed.jsp";
    }

    // Add new car form
    @GetMapping("/newcar")
    public String newCar() {
        return "NewCarEntry.html";   
    }

    // Save car
    @PostMapping("/savecar")
    public String saveCar(UsedCar car, Model model) {
        carServices.addNewCar(car);
        model.addAttribute("car", car);
        return "NewCarAdded.jsp";
    }

    // Dashboard
    @GetMapping("/dashboard")
    public String dashboard() {
        return "AdminPanel.jsp";
    }
    @GetMapping("/cars")
    public String carsPage() {
        return "carlist.html";
    }
    
   // Modify car
    @GetMapping("/editcar")
    public String editCar() {
        return "EditCar.jsp";
    }

    // Delete car
    @GetMapping("/deletecar")
    public String deleteCar() {
        return "DeleteCar.jsp";
    }
}