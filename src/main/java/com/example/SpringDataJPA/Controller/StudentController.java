package com.example.SpringDataJPA.Controller;
import com.example.SpringDataJPA.DTO.StudentRequestDTO;
import com.example.SpringDataJPA.DTO.StudentResponseDTO;
import com.example.SpringDataJPA.Entity.Student;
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
    StudentController(StudentService studentService, StudentRequestDTO studentRequestDTO) {
        this.studentService = studentService;
        this.studentRequestDTO = studentRequestDTO;
    }

    @GetMapping("/getall")
    public ResponseEntity<List<StudentResponseDTO>> getStudent() {
        List<StudentResponseDTO> res = studentService.getAllStudents();
        return ResponseEntity.ok(res);
    }

    @PostMapping("/add")
    public ResponseEntity<String> addStudent(@RequestBody StudentRequestDTO studentRequestDTO) {
        studentService.addStudent(studentRequestDTO);
        return ResponseEntity.ok("ok");
    }

    @PutMapping("/updatestudent/{id}")
    public ResponseEntity<String> updateStudent(@PathVariable int id, @RequestBody Student student) {
        String result = studentService.updateStudent(id, student);
        return ResponseEntity.ok(result);
    }

  @PatchMapping("/updatefield/{id}")
      public ResponseEntity<String> updatefield(@PathVariable int id, @RequestBody Student student){
          String res = studentService.updatefield(id, student);
          return ResponseEntity.ok(res);
      }


@DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable int id){
       String res=  studentService.deletestudent(id);
        return ResponseEntity.ok(res);

}
}


