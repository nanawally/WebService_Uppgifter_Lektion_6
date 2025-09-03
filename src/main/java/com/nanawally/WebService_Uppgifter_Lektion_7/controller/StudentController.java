package com.nanawally.WebService_Uppgifter_Lektion_7.controller;

import com.nanawally.WebService_Uppgifter_Lektion_7.model.Student;
import com.nanawally.WebService_Uppgifter_Lektion_7.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController("/")
public class StudentController {

    @Autowired
    private final StudentRepository studentRepository;

    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @GetMapping("/students")
    public ResponseEntity<List<Student>> getAllStudents() {
       List<Student> studentList = studentRepository.findAll();
       if (studentList.isEmpty()){
           return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
       }
       return ResponseEntity.ok().body(studentList);
    }

    @GetMapping("/students/{id}")
    public ResponseEntity<Optional<Student>> getStudentById(@PathVariable long id) {
        Optional<Student> optionalStudent = studentRepository.findById(id);
        if (optionalStudent.isPresent()) {
            Student actualStudent = optionalStudent.get();
            return ResponseEntity.status(HttpStatus.OK).body(Optional.of(actualStudent));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @PostMapping("/newstudent")
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
        if (studentRepository.findStudentByEmail(student.getEmail()).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        studentRepository.save(student);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

}
