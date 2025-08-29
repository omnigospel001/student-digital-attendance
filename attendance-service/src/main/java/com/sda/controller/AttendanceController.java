package com.sda.controller;

import com.sda.course.CourseResponse;
import com.sda.request.AttendanceRequest;
import com.sda.service.AttendanceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/attendance")
@RequiredArgsConstructor
public class AttendanceController {

    private final AttendanceService attendanceService;

    @PutMapping
    public ResponseEntity<CourseResponse> attendance(@RequestBody @Valid AttendanceRequest attendanceRequest) {

       return ResponseEntity.ok().body(attendanceService.attendance(attendanceRequest));
    }
}
