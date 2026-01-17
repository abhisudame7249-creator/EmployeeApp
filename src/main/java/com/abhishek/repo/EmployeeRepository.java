package com.abhishek.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abhishek.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
	
//	Optional<Employee> findByEmailAndPassword(String emial, String password);
}
