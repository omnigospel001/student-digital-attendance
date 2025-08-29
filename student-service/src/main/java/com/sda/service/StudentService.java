package com.sda.service;

import com.sda.entity.Student;
import com.sda.mapper.Mapper;
import com.sda.repository.StudentRepo;
import com.sda.request.StudentRequest;
import com.sda.response.StudentResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepo studentRepo;
    private final Mapper mapper;

    public Student registerStudent(StudentRequest studentRequest) {
    return studentRepo.save(mapper.mapper(studentRequest));
    }

    public StudentResponse getStudentById(Integer studentId) {
        var student =  studentRepo.findByStudentId(studentId);
        return mapper.getStudentById(student);
    }

    public Integer grabStudentById(Integer studentId) {
        var student =  studentRepo.findByStudentId(studentId);
        return student.getStudentId();
    }

    public List<Student> getAllStudent() {
       return studentRepo.findAll();
    }
}
