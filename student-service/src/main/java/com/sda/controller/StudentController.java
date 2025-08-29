package com.sda.controller;

import com.sda.entity.Student;
import com.sda.request.StudentRequest;
import com.sda.response.StudentResponse;
import com.sda.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/signup")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @PostMapping
    public ResponseEntity<Student> register(@RequestBody @Valid StudentRequest studentRequest) {
        return ResponseEntity.ok().body(studentService.registerStudent(studentRequest));
    }

    @GetMapping("/{student-id}")
    public ResponseEntity<StudentResponse> getStudentById(@PathVariable("student-id") Integer studentId) {
        return ResponseEntity.ok().body(studentService.getStudentById(studentId));
    }

    @GetMapping("/grab/{student-id}")
    public ResponseEntity<Integer> grabStudentById(@PathVariable("studentId-grab") Integer studentId) {
        return ResponseEntity.ok().body(studentService.grabStudentById(studentId));
    }

    @GetMapping("/all")
    public ResponseEntity<List<Student>> getAllStudent() {
        return ResponseEntity.ok().body(studentService.getAllStudent());
    }

}
