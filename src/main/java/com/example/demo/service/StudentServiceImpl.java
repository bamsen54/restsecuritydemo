package com.example.demo.service;

import com.example.demo.dto.StudentCreateDto;
import com.example.demo.dto.StudentDto;
import com.example.demo.dto.StudentUpdateDto;
import com.example.demo.entity.Student;
import com.example.demo.exception.StudentNotFoundException;
import com.example.demo.mapper.StudentMapper;
import com.example.demo.repository.StudentRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    private final StudentRepo repo;

    public StudentServiceImpl(StudentRepo repo) {
        this.repo = repo;
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentDto> findAll() {
        return repo.findAll().stream()
                   .map(StudentMapper::toDto)
                   .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public StudentDto findById(Long id) {
        return repo.findById(id)
                   .map(StudentMapper::toDto)
                   .orElseThrow(() -> new StudentNotFoundException(id));
    }

    @Override
    @Transactional
    public StudentDto create(StudentCreateDto dto) {
        Student entity = StudentMapper.fromCreate(dto);
        Student saved  = repo.save(entity);
        return StudentMapper.toDto(saved);
    }

    @Override
    @Transactional
    public StudentDto update(Long id, StudentUpdateDto dto) {
        Student student = repo.findById(id)
                              .orElseThrow(() -> new StudentNotFoundException(id));
        StudentMapper.applyUpdate(student, dto);
        Student updated = repo.save(student);
        return StudentMapper.toDto(updated);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if(!repo.existsById(id))
            throw new StudentNotFoundException(id);

        repo.deleteById(id);
    }
}

