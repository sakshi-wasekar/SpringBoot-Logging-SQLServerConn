package com.example.my_springboot_app;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.my_springboot_app.entity.Accounts;
import com.example.my_springboot_app.entity.Customer;
import com.example.my_springboot_app.services.AccountService;
import com.example.my_springboot_app.services.CustomerService;

@CrossOrigin(origins="http://localhost:5173/")
@RestController
public class Hello {

    private static final Logger logger = LoggerFactory.getLogger(Hello.class);

    private final CustomerService customerService;
    
    private final AccountService accountService;
    
    public Hello(CustomerService customerService, AccountService accountService) {
        this.customerService = customerService;
        this.accountService = accountService;
    }
    

    @GetMapping("/api")
    public ResponseEntity<?> getAllNum(){
        int[] arr = {11,2,3,4,56}; //null;
        // System.out.println(arr[0]);
        System.out.println(arr[0]);

        HashMap<String, String> map = new HashMap<>();
        map.put("response", "Array element at 0th position= " + arr[0]);

        logger.info("result: " + map);
        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(map);
    }

    @GetMapping("/download-file")
    public ResponseEntity<?> downloadFile() throws IOException{
        
        File pdfFile = new File("C:\\Users\\TRUST\\Downloads/Holiday List 2025_Revised.pdf"); 
        InputStreamResource inpStreamresource = new InputStreamResource(new FileInputStream(pdfFile));

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=sample.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .contentLength(pdfFile.length())
                .body(inpStreamresource);
    }

    @GetMapping("/api/customer")
    public ResponseEntity<?> getCustomer(@RequestParam Long id){

        Optional<Customer> customerOpt = customerService.getCust(id);

        logger.info("resss: " + customerOpt.get().getFullName());
    
        if (customerOpt.isEmpty()) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Customer with ID " + id + " not found");
        }

        // 3. Prepare the successful response
        Map<String, Customer> map = new HashMap<>();
        map.put("response", customerOpt.get());

        logger.info("result: " + map);
        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(map);
    }

    @GetMapping("/api/balance")
    public ResponseEntity<?> getHighestBalance(){

        String max2Highest = accountService.getMaxBal();

        logger.info("resss Balance: " + max2Highest);

        if (max2Highest.isEmpty()) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("not found");
        }

        // 3. Prepare the successful response
        Map<String, String> map = new HashMap<>();
        map.put("response", max2Highest);

        logger.info("result: " + map);
        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(map);
    }
}
