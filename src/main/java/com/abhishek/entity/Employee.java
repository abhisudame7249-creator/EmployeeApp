package com.abhishek.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;


@Data
@Entity
public class Employee {

	@Id 
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@NotBlank(message = "Name can't be Empty")
	@Size(min = 2,max = 10,message = "name should be min 3 and max 10")
	private String name;
	
	@NotBlank(message = "Email can't be Empty")
	private String email;
	
	@NotBlank(message = "Password can't be Empty")
	@Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9])(?=.*[@$!%*?&])[A-Za-z0-9@$!%*?&]{8,}$")
	private String password;
	
	@NotBlank(message = "Address can't be Empty")
	private String address;
	
	@NotNull(message = "Salary can't be Empty")
	@Positive(message = "salary should be positive")
	private double salary;
	
	@NotBlank(message = "dep can't be Empty")
	private String department;
	
	@NotBlank(message = "Gender can't be Empty")
	private String gender;
	
	
}
