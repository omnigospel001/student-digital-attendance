package com.sda.repository;

import com.sda.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CourseRepo extends JpaRepository<Course, Integer> {
    Optional<Course> findByCourseId(Integer courseId);
    Optional<Course> findByCourseIdAndCourse(Integer courseId, String course);
}
