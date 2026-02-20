package com.example.my_springboot_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.my_springboot_app.entity.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long>{
 
    
}
