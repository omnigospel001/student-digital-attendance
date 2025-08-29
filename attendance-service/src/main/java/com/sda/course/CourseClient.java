package com.sda.course;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Optional;

@FeignClient(name = "course-service")
public interface CourseClient {

    @GetMapping("/course/attend/{course-id}/{course}")
    Optional<CourseResponse> findByCourseIdAndCourse(@PathVariable("course-id") Integer courseId,
                                                     @PathVariable("course") String course);
}
