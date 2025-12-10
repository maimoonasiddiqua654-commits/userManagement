package com.example.controller;

import java.util.*;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.entity.Student;
import com.example.service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {


private final StudentService service;


public StudentController(StudentService service) {
this.service = service;
}


@PostMapping
public Student addStudent(@RequestBody Student student) {
return service.addStudent(student);
}


@GetMapping("/names")
public List<String> getNames() {
return service.getAllNames();
}


@GetMapping("/ages")
public Set<Integer> getAges() {
return service.getAllAges();
}


@GetMapping("/map")
public Map<Long, String> getStudentMap() {
return service.getStudentMap();
}


@GetMapping
public List<Student> getAllStudentsFromDB() {
return service.getAllFromDB();
}
}