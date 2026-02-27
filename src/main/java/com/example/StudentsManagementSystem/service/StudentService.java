package com.example.StudentsManagementSystem.service;

import com.example.StudentsManagementSystem.dto.StudentRequestDTO;
import com.example.StudentsManagementSystem.entity.Student;
import com.example.StudentsManagementSystem.entity.Users;

import java.util.List;

public interface StudentService {
    Student add(StudentRequestDTO dto);
    List<Student> all();
    Student update( int id ,StudentRequestDTO dto);
     void  delete(int id);
    Users findByUsername(String username);
    List<Users> showAll();

}
