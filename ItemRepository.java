package com.tnsif.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tnsif.Entity.Item;

public interface ItemRepository extends JpaRepository<Item, Integer> {

}