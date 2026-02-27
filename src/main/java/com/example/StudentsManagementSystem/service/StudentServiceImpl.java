package com.example.StudentsManagementSystem.service;
import com.example.StudentsManagementSystem.dto.StudentRequestDTO;
import com.example.StudentsManagementSystem.entity.Student;
import com.example.StudentsManagementSystem.entity.Users;
import com.example.StudentsManagementSystem.exception.ErrorMessage;
import com.example.StudentsManagementSystem.exception.ResourceNotFoundException;
import com.example.StudentsManagementSystem.repository.StudentRepository;
import com.example.StudentsManagementSystem.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repo;

    public StudentServiceImpl(StudentRepository repo) {
        this.repo = repo;
    }
    @Autowired
    private UserRepository userRepo;

    @Autowired
    private  ModelMapper modelMapper;

//    public Student add(StudentRequestDTO dto) {
//        Student s = new Student();
//        s.setName(dto.getName());
//        s.setEmail(dto.getEmail());
//       // s.setAge(dto.getAge());
//        return repo.save(s);
//    }
@Override
public Student add(StudentRequestDTO dto) {
    Student student = modelMapper.map(dto, Student.class);
    return repo.save(student);
}

    public List<Student> all() {
        return repo.findAll();
    }


    public Student update(int id, StudentRequestDTO dto) {

        Student student = repo.findById((long) id)
                .orElseThrow(() -> new ResourceNotFoundException(ErrorMessage.STUDENT_NOT_FOUND));

        student.setName(dto.getName());
        student.setEmail(dto.getEmail());
   //     student.setAge(dto.getAge());

        return repo.save(student);
    }


    public void delete(int id) {

        Student student = repo.findById((long) id)
                .orElseThrow(() -> new ResourceNotFoundException(ErrorMessage.STUDENT_NOT_FOUND));
        repo.delete(student);

    }
    @Override
    public Users findByUsername(String username) {
        return userRepo.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException(ErrorMessage.USER_NOT_FOUND));
    }

    @Override
    public List<Users> showAll() {
        return userRepo.findAll();
    }


}
