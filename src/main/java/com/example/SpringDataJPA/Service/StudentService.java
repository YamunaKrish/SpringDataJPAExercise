package com.example.SpringDataJPA.Service;

import com.example.SpringDataJPA.DTO.StudentRequestDTO;
import com.example.SpringDataJPA.DTO.StudentResponseDTO;
import com.example.SpringDataJPA.Entity.Student;
import com.example.SpringDataJPA.Mapper.StudentMapper;
import com.example.SpringDataJPA.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class StudentService {

    private StudentRepository studentRepository;
    private StudentMapper studentMapper;
    private StudentRequestDTO studentRequestDTO;


    @Autowired
       StudentService(StudentRepository studentRepository, StudentMapper studentMapper,StudentRequestDTO studentRequestDTO){
        this.studentRepository=studentRepository;
        this.studentMapper=studentMapper;
        this.studentRequestDTO=studentRequestDTO;

    }

    public List<StudentResponseDTO> getAllStudents() {
       return studentRepository.findAll()
                .stream()

                .map(studentMapper::toDTO)

                .collect(Collectors.toList());

    }

public String addStudent(StudentRequestDTO studentRequestDTO){
       Student st= new Student();
       st.setId(studentRequestDTO.getId());
       st.setName(studentRequestDTO.getName());
       st.setEmail(studentRequestDTO.getEmail());
       st.setAge(studentRequestDTO.getAge());
       st.setEnrollerDate(studentRequestDTO.getEnrollerDate());
       studentRepository.save(st);
       return "added successfully";

}

    public String updateStudent(int id, Student student) {
        Optional<Student> res = studentRepository.findById(id);
        if (res.isPresent()) {
            Student s = res.get();
            s.setId(id);
            s.setName(student.getName());
            s.setEmail(student.getEmail());
            s.setAge(student.getAge());
            s.setEnrollerDate(student.getEnrollerDate());
            studentRepository.save(s);


            return "Student updated successfully!";
        } else {
            return "Student not found with id: " + id;
        }
    }

    public String updatefield(int id, Student student){
        Optional<Student> res = studentRepository.findById(id);
        if (res.isPresent()) {
            Student s = res.get();
            s.setId(id);
            s.setEnrollerDate(student.getEnrollerDate());
            studentRepository.save(s);
            return "Student updated successfully!";
        } else {
            return "Student not found with id: " + id;
        }
    }


    public String deletestudent(int id){
        Optional<Student> res= studentRepository.findById(id);
        if(res.isPresent()){
            studentRepository.deleteById(id);
            return "successfully deleted";
        }
        else{
            return " id not found";
        }
    }


}
