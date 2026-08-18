package com.himaniprojects.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.himaniprojects.model.Employee;
import com.himaniprojects.services.EmployeeService;

import jakarta.servlet.http.HttpServletRequest;

@Controller
//@RestController
public class EmployeeController {
@GetMapping("/")
public String employeeApi()
{
	System.out.println("This is employee api..");
	//return"api executed..";
	return "index.html";
}
@GetMapping("/login")
public String showLoginPage()
{
	return"login.html";
}
@GetMapping("employeeregistration")
public String showRegistrationPage()
{
	System.out.println("Registration page...");
	return"employeeregistration.html";
}
@RequestMapping
public String showHomePage()
{
	System.out.println("Home page...");
	return"homepage.html";
}
@PostMapping("/login-endpoint")
public String checkLogin(@RequestParam String username,
                         @RequestParam String password)
{
    return "homepage.html";
}
@RequestMapping(value="/registerEmployee", method=RequestMethod.POST)
public String addEmployee(@ModelAttribute Employee employee)
{
    System.out.println("Employee = " + employee);

    boolean empdata = employeeService.addEmployee(employee);

    if(empdata)
    {
        return "redirect:/registrationsuccess.html";
    }
    else
    {
        return "redirect:/employeeregistration.html";
    }
}
@Autowired
EmployeeService employeeService;
}
