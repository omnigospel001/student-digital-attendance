package com.sda.response;

public record StudentResponse(
        Integer studentId,
        String firstName,
        String lastName,
        String email,
        String password
) {
}
