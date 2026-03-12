package com.example.demo.controller;

import com.example.demo.dto.StudentCreateDto;
import com.example.demo.dto.StudentDto;
import com.example.demo.dto.StudentUpdateDto;
import com.example.demo.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public List<StudentDto> getAll(){
        return studentService.findAll();
    }

    @GetMapping("/{id}")
    public StudentDto get(@PathVariable Long id){
        return studentService.findById(id);
    }

    @PostMapping
    public ResponseEntity<StudentDto> create(@RequestBody @Valid StudentCreateDto dto){
        StudentDto saved = studentService.create(dto);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(saved.id())
                .toUri();
        return ResponseEntity.created(location).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentDto> update(@PathVariable Long id, @RequestBody @Valid StudentUpdateDto dto){
        StudentDto saved = studentService.update(id, dto);

        return ResponseEntity.ok(saved);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        studentService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
