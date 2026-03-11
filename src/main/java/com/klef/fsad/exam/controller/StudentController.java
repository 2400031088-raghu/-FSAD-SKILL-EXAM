package com.klef.fsad.exam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klef.fsad.exam.model.Student;
import com.klef.fsad.exam.repository.StudentRepository;

@RestController
public class StudentController 
{
    @Autowired
    StudentRepository repo;

    @PostMapping("/add")
    public String addStudent(@RequestBody Student s)
    {
        repo.save(s);
        return "Student Added Successfully";
    }
}