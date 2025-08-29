package com.sda.repository;

import com.sda.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepo extends JpaRepository<Student, Integer> {
    Student findByStudentId(Integer studentId);
}
