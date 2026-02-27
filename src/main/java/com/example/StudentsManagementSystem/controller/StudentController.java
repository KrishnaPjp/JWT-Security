package com.example.StudentsManagementSystem.controller;

import com.example.StudentsManagementSystem.dto.StudentRequestDTO;
import com.example.StudentsManagementSystem.entity.Student;
import com.example.StudentsManagementSystem.entity.Users;
import com.example.StudentsManagementSystem.service.StudentService;
import org.slf4j.LoggerFactory;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import java.util.List;


@RestController
@RequestMapping("/admin")
public class StudentController {

    private static final Logger logger=
            LoggerFactory.getLogger(StudentController.class);

    private final StudentService service;

    public StudentController(StudentService service) {

        this.service = service;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/add")
    public Student add(@RequestBody StudentRequestDTO dto) {
        logger.info("request save ");
        return service.add(dto);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/only")
    public List<Student> all() {
        logger.info("Hi I am krishna");
        return service.all();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/update/{id}")
    public Student studentUpdate(@PathVariable int id,
                                 @RequestBody StudentRequestDTO dto){

        return service.update(id,dto);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/delete/{id}")
    public void deleteStudent(@PathVariable int id){
        service.delete(id);
    }
    @GetMapping("/userdata")
    public Users getLoggedInUser(Authentication authentication) {

        String username = authentication.getName();
        return service.findByUsername(username);

    }
    @PreAuthorize("hasRole('USER')")
    @GetMapping("/allUsers")
    public List<Users> showAllUsers(){
        return service.showAll();
    }
}
