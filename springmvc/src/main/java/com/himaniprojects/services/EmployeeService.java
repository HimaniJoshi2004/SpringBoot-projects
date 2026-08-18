package com.himaniprojects.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.himaniprojects.dao.EmployeeDao;
import com.himaniprojects.model.Employee;

@Service
public class EmployeeService {
   @Autowired
   EmployeeDao employeeDao;
   
   public boolean addEmployee(Employee employee)
   {
	  Employee employee2= employeeDao.save(employee);
	  if(employee!=null)
	  
		 return true;
	  
	  else
	  return false;
   }
   
}
