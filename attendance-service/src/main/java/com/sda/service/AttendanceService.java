package com.sda.service;

import com.sda.course.CourseClient;
import com.sda.course.CourseResponse;
import com.sda.request.AttendanceRequest;
//import jakarta.persistence.EntityNotFoundException;
import jakarta.ws.rs.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.lang.module.FindException;

@Service
@RequiredArgsConstructor
public class AttendanceService {

    public final CourseClient courseClient;

    public CourseResponse attendance(AttendanceRequest attendanceRequest) {

        System.out.println("Id Request: "+ attendanceRequest.getCourseId());
        var course = courseClient.findByCourseIdAndCourse(attendanceRequest.getCourseId(), attendanceRequest.getCourse())
                .orElseThrow(() -> new FindException("No Student with this course available"));

        return new CourseResponse(
                course.course(),
                course.attendance()
        );

    }
}

