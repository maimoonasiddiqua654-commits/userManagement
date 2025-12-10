package com.example.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.example.entity.Student;
import com.example.repository.StudentRepository;


@Service
public class StudentService {


private final StudentRepository repository;


// Using Collections
private final List<String> nameList = new ArrayList<>();
private final Set<Integer> ageSet = new HashSet<>();
private final Map<Long, String> studentMap = new HashMap<>();


public StudentService(StudentRepository repository) {
this.repository = repository;
}


public Student addStudent(Student student) {
// Save to DB
Student saved = repository.save(student);


// Add to Collections
nameList.add(saved.getName());
ageSet.add(saved.getAge());
studentMap.put(saved.getId(), saved.getName());


return saved;
}


public List<String> getAllNames() {

return nameList;
}


public Set<Integer> getAllAges() {
return ageSet;
}


public Map<Long, String> getStudentMap() {
return studentMap;
}


public List<Student> getAllFromDB() {
return repository.findAll();
}
}
