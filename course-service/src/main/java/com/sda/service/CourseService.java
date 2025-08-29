package com.sda.service;

import com.sda.entity.Course;
import com.sda.mapper.Mapper;
import com.sda.repository.CourseRepo;
import com.sda.request.CourseRequest;
import com.sda.response.CourseResponse;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.NoResultException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class CourseService {

    private final CourseRepo courseRepo;
    private final Mapper mapper;

    public Course saveCourse(CourseRequest courseRequest) {
       return courseRepo.save(mapper.saveCourse(courseRequest));
    }

    public List<CourseResponse> courses() {
        return courseRepo.findAll()
                .stream()
                .map(mapper::courseResponse)
                .collect(Collectors.toList());
    }

    public CourseResponse findByCourseId(Integer courseId) {
    return this.courseRepo.findByCourseId(courseId).map(mapper::courseResponse)
            .orElseThrow(() -> new NoResultException("No Course Found - Try registering this course"));
    }

    public CourseResponse findByCourseIdAndCourse(Integer courseId, String course) {
        Course foundCourse = courseRepo.findByCourseIdAndCourse(courseId, course)
                .orElseThrow(() -> new EntityNotFoundException("User not found with this identity"));

       int result = foundCourse.getAttendance() + 1;
       foundCourse.setAttendance(result);
       courseRepo.save(foundCourse);

       return new CourseResponse(
               foundCourse.getCourse(),
               foundCourse.getAttendance(),
               foundCourse.getStudentId()
       );

    }
}

