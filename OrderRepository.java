package com.tnsif.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tnsif.Entity.Order;

public interface OrderRepository extends JpaRepository<Order, Integer> {

}