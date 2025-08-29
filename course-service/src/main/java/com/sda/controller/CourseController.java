package com.sda.controller;

import com.sda.entity.Course;
import com.sda.request.CourseRequest;
import com.sda.response.CourseResponse;
import com.sda.service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("course")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @PostMapping("/save")
    public ResponseEntity<Course> saveCourse(@RequestBody @Valid CourseRequest courseRequest) {
        return ResponseEntity.ok().body(courseService.saveCourse(courseRequest));
    }

    @GetMapping("/all")
    public ResponseEntity<List<CourseResponse>> findAll() {
        return ResponseEntity.ok().body(courseService.courses());
    }

    @GetMapping("/{course-id}")
    public ResponseEntity<CourseResponse> findByCourseId(@PathVariable("course-id") Integer courseId) {
        return ResponseEntity.ok().body(courseService.findByCourseId(courseId));
    }

    @GetMapping("/attend/{course-id}/{course}")
    public ResponseEntity<CourseResponse> findByCourseIdAndCourse(@PathVariable("course-id") Integer courseId,
                                                                  @PathVariable("course") String course) {
        return ResponseEntity.ok().body(courseService.findByCourseIdAndCourse(courseId, course));
    }

}
