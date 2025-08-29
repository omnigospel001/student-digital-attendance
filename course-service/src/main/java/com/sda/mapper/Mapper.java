package com.sda.mapper;

import com.sda.entity.Course;
import com.sda.request.CourseRequest;
import com.sda.response.CourseResponse;
import com.sda.student.StudentClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.lang.module.FindException;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class Mapper {

    private final StudentClient studentClient;

    public Course saveCourse(CourseRequest courseRequest) {

        System.out.println("Student Is Request: "+ courseRequest.getStudentId());

        if (courseRequest.getCourse() == null) {
            return null;
        }

        var student = studentClient.getStudentById(courseRequest.getStudentId())
                .orElseThrow(() -> new FindException("No Student with this Id available"));


        System.out.println("Student Is Storing studentId: "+ student.studentId());
        System.out.println("Student Is Storing student: "+ student);


        return Course.builder()
                .course(courseRequest.getCourse())
                .studentId(student.studentId())
                .createdDate(LocalDateTime.now())
                .build();
    }

    public CourseResponse courseResponse(Course course) {
        if (course == null) {
            return null;
        }

        return new CourseResponse(
                course.getCourse(),
                course.getAttendance(),
                course.getStudentId()
        );
    }
}
