package com.tnsif.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tnsif.Entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {

}