package com.sda.response;

public record CourseResponse(
        String course,
        int attendance,
        Integer studentId
) {
}
