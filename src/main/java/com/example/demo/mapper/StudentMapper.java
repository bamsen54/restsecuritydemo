package com.example.demo.mapper;

import com.example.demo.dto.StudentCreateDto;
import com.example.demo.dto.StudentDto;
import com.example.demo.dto.StudentUpdateDto;
import com.example.demo.entity.Student;

public class StudentMapper {

    private StudentMapper() {}

    public static StudentDto toDto(Student s) {
        return new StudentDto(s.getId(), s.getFirstName(), s.getLastName(), s.getEmail());
    }

    public static Student fromCreate(StudentCreateDto d) {
        return new Student(d.firstName(), d.lastName(), d.email());
    }

    public static void applyUpdate(Student s, StudentUpdateDto d) {
        s.setFirstName(d.firstName());
        s.setLastName(d.lastName());
        s.setEmail(d.email());
    }
}
