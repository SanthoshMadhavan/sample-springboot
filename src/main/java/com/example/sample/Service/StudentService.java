package com.example.sample.Service;

import com.example.sample.Repository.StudentRepository;
import com.example.sample.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {
   private final StudentRepository repository;
   public StudentService(StudentRepository repository){
       this.repository = repository;
   }
    public Student saveStudent(Student student){
       return repository.save(student);
    }
    public List<Student> getStudents(){
        return repository.findAll();
    }
}
