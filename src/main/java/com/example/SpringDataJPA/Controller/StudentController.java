package com.example.SpringDataJPA.Controller;

import com.example.SpringDataJPA.DTO.StudentRequestDTO;
import com.example.SpringDataJPA.DTO.StudentResponseDTO;
import com.example.SpringDataJPA.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class StudentController {

    private StudentService studentService;
    private StudentRequestDTO studentRequestDTO;

    @Autowired
    StudentController(StudentService studentService,StudentRequestDTO studentRequestDTO){
        this.studentService=studentService;
        this.studentRequestDTO=studentRequestDTO;
    }

    @GetMapping("/getall")
    public ResponseEntity<List<StudentResponseDTO>> getStudent(){
        List<StudentResponseDTO> res = studentService.getAllStudents();
        return ResponseEntity.ok(res);

    }
@PostMapping("/add")
    public ResponseEntity<String> addStudent(@RequestBody StudentRequestDTO studentRequestDTO){
        studentService.addStudent(studentRequestDTO);
        return ResponseEntity.ok("ok");
    }


}
