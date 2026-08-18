package com.himaniprojects.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.himaniprojects.model.Employee;

public interface EmployeeDao extends JpaRepository<Employee,Integer>{

}
