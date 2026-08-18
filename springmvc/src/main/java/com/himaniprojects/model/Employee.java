package com.himaniprojects.model;

import org.springframework.stereotype.Component;
import lombok.Data;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;

@Component
@Entity
@Data

public class Employee {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column
      private int empid;
	@Column
	   private String username;
	@Column
	    private String firstname;
	@Column
	    private String lastname;
	@Column
	private String email;
	@Column
	private long mobile;
	@Column
	    private String password;

}
