package com.example.entity;
import jakarta.persistence.*;
import lombok.Data;


@Data
@Entity
public class Student {


@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;


private String name;
private int age;
@Override
public String toString() {
	return "Student [id=" + id + ", name=" + name + ", age=" + age + "]";
}
}