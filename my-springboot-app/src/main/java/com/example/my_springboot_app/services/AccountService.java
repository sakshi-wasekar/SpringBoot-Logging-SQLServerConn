package com.example.my_springboot_app.services;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.my_springboot_app.entity.Accounts;
import com.example.my_springboot_app.entity.Customer;
import com.example.my_springboot_app.repository.AccountRepository;
import com.example.my_springboot_app.repository.CustomerRepository;

@Service
public class AccountService {
    
    AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {    
        this.accountRepository = accountRepository;
    }

    public String getMaxBal(){

        List<Accounts> accList = accountRepository.findAll();

        Double highestBal = accList.stream()
        .map(Accounts :: getBalance)
        .distinct()
        .sorted(Comparator.reverseOrder())
        .skip(2)
        .findFirst()
        .orElse(0.00);


        System.out.println("Balance = " + String.format("%.2f",highestBal));
    

        return String.format("%.2f",highestBal);

    }
}
