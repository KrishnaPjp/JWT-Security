package com.example.StudentsManagementSystem.repository;

import com.example.StudentsManagementSystem.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
