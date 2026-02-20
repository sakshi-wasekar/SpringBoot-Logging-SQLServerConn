package com.example.my_springboot_app.services;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.my_springboot_app.entity.Customer;
import com.example.my_springboot_app.repository.CustomerRepository;

@Service
public class CustomerService {

    CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {    
        this.customerRepository = customerRepository;
    }

    public Optional<Customer> getCust(Long id){

        Optional<Customer> custDetails= customerRepository.findById(id);

        System.out.println("Name = " + custDetails.get().getFullName());
        System.out.println("ClientId = " + custDetails.get().getClientId());
        return custDetails;

    }
}
