package com.hemant.Student.management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hemant.Student.management.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

}