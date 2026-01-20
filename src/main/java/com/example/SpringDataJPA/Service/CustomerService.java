package com.example.SpringDataJPA.Service;

import com.example.SpringDataJPA.Entity.Customer;
import com.example.SpringDataJPA.Repository.CustomerRepo;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    private CustomerRepo customerRepo;
   // private BCryptPasswordEncoder encoder;


    @Autowired
    public CustomerService(CustomerRepo customerRepo) {
        this.customerRepo= customerRepo;
    }

    public Boolean saveCustomer(Customer customer){
       // String encrypted =encoder.encode(customer.getEmail());
      //  customer.setEmail(encrypted);


        Customer saved = customerRepo.save(customer);
        return saved.getCid() !=null;
        }
    }



