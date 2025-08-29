package com.sda.student;

import com.sda.response.CourseResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Optional;

@FeignClient(
        name = "student-service",
        url = "${application.config.student-url}"
)
public interface StudentClient {

    @GetMapping("/{student-id}")
    Optional<CourseResponse> getStudentById(@PathVariable("student-id") Integer studentId);

    @GetMapping("/grab/{student-id}")
    Optional<CourseResponse> grabStudentById(@PathVariable("student-id") Integer studentId);

}
