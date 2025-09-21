package com.example.SpringDataJPA.Entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDate;
@Data
@Entity
@Table(name="student")
public class Student {
    @Id
    int id;
    String name;
    String email;
    int age;
    LocalDate enrollerDate;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public LocalDate getEnrollerDate() {
        return enrollerDate;
    }

    public void setEnrollerDate(LocalDate enrollerDate) {
        this.enrollerDate = enrollerDate;
    }
}
