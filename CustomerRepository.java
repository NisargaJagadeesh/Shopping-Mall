package com.tnsif.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tnsif.Entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {

}