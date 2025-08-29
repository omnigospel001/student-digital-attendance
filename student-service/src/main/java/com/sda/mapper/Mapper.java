package com.sda.mapper;

import com.sda.entity.Student;
import com.sda.request.StudentRequest;
import com.sda.response.StudentResponse;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class Mapper {

    public Student mapper(StudentRequest studentRequest) {

        if (studentRequest == null) {
           return null;
        }
        return Student.builder()
                .firstName(studentRequest.getFirstName())
                .lastName(studentRequest.getLastName())
                .email(studentRequest.getEmail())
                .password(studentRequest.getPassword())
                .createdDate(LocalDateTime.now())
                .build();
    }

    public StudentResponse getStudentById(Student student) {

        if (student.getStudentId() == null) {
            return null;
        }

        return new StudentResponse(
                student.getStudentId(),
                student.getFirstName(),
                student.getLastName(),
                student.getEmail(),
                student.getPassword()
        );
    }
}
