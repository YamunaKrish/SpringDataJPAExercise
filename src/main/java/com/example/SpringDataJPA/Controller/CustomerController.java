package com.example.SpringDataJPA.Controller;


import com.example.SpringDataJPA.Entity.Customer;
import com.example.SpringDataJPA.Service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {

    private CustomerService customerService;

    @Autowired
    public CustomerController(CustomerService customerService) {
        this.customerService=customerService;

    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody Customer customer){
        Boolean reg= customerService.saveCustomer(customer);
        if(reg){
            return ResponseEntity.ok("success");
        }
        else{
            return ResponseEntity.ok("failed");
        }

    }
}
