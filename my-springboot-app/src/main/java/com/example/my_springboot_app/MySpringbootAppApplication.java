package com.example.my_springboot_app;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.my_springboot_app.repository.CustomerRepository;

@SpringBootApplication
public class MySpringbootAppApplication {

	int count;

	public MySpringbootAppApplication(int count) {
		this.count=count;
    }
	
	public MySpringbootAppApplication() {
    }

	public static void main(String[] args) {
		MySpringbootAppApplication app = new MySpringbootAppApplication(100);

		System.out.println("Count= "+ app.count);

		SpringApplication.run(MySpringbootAppApplication.class, args);
	}

	@Bean
    public CommandLineRunner testConnection(CustomerRepository repository) {
        return args -> {
            System.out.println("Connecting to SQL Server...");
            long count = repository.count();
            System.out.println("Connection successful! Total records: " + count);
        };
    }
}
