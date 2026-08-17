package com.tnsif.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tnsif.Entity.Customer;
import com.tnsif.Repository.CustomerRepository;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    // Create or Update Customer
    public Customer saveCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    // Get all Customers
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    // Get Customer by ID
    public Customer getCustomerById(int id) {
        return customerRepository.findById(id).orElse(null);
    }

    // Delete Customer
    public void deleteCustomer(int id) {
        customerRepository.deleteById(id);
    }
}