package com.himaniprojects.usedcars.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.himaniprojects.usedcars.entities.UsedCar;

@Repository

public interface UsedCarsRepo  extends JpaRepository<UsedCar , Integer>{
	

}
