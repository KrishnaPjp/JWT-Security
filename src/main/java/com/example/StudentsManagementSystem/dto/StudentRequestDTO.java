package com.example.StudentsManagementSystem.dto;

public class StudentRequestDTO {
    private String name;

    private String email;
  //  private int age;

    public StudentRequestDTO(String name, String email) {
        this.name = name;
        this.email = email;
      //  this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
//
//    public int getAge() {
//        return age;
//    }
//
//    public void setAge(int age) {
//        this.age = age;
//    }
}
