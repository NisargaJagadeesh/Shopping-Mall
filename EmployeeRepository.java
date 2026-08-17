package com.tnsif.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tnsif.Entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

}