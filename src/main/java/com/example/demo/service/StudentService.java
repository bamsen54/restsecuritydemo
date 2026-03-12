package com.example.demo.service;

import com.example.demo.dto.StudentCreateDto;
import com.example.demo.dto.StudentDto;
import com.example.demo.dto.StudentUpdateDto;
import com.example.demo.entity.Student;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface StudentService {

    List<StudentDto> findAll();
    StudentDto findById(Long id);
    StudentDto create(StudentCreateDto dto);
    StudentDto update(Long id, StudentUpdateDto dto);
    void delete(Long id);
}
