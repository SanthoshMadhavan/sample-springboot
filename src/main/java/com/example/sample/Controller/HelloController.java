package com.example.sample.Controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class HelloController {
    @GetMapping("/getList")
     public String getStudent(){
         return "List of Students";
     }
     @PostMapping("/add")
     public String addStudent(){
        return "Student added successfully";
     }
     @PutMapping("/{id}")
     public String updateStudent(@PathVariable int id){
        return "Student "+id+" updated";
     }
     @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id){
        return "Student "+id+" deleted";    
     }
}
