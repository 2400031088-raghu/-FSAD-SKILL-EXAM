package com.klef.fsad.exam.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klef.fsad.exam.model.Student;

public interface StudentRepository extends JpaRepository<Student, Integer>
{

}