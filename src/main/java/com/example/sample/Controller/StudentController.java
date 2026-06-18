package com.example.sample.Controller;

import com.example.sample.Service.StudentService;
import com.example.sample.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {
     private final StudentService service;
     public StudentController(StudentService service){
         this.service = service;
     }
     @PostMapping
    public Student create(@RequestBody Student student){
         return service.saveStudent(student);
     }
     @GetMapping
    public List<Student> getStudents(){
         return service.getStudents();
     }
}
