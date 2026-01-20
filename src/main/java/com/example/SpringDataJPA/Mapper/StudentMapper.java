package com.example.SpringDataJPA.Mapper;

import com.example.SpringDataJPA.DTO.StudentResponseDTO;
import com.example.SpringDataJPA.Entity.Student;
import org.springframework.stereotype.Component;

@Component
public class StudentMapper {

    public StudentResponseDTO toDTO(Student student) {
        if (student == null) return null;

        StudentResponseDTO dto = new StudentResponseDTO();
       // dto.setId(student.getId());
        dto.setName(student.getName());
        dto.setEmail(student.getEmail());
        dto.setAge(student.getAge());
        dto.setEnrollerDate(student.getEnrollerDate());


        return dto;
    }


    }

