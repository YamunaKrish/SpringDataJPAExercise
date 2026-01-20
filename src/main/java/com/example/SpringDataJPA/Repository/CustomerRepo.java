package com.example.SpringDataJPA.Repository;

import com.example.SpringDataJPA.Entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface CustomerRepo extends JpaRepository<Customer,Integer> {



}
