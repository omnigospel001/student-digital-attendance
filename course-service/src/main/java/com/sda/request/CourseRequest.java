package com.sda.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class CourseRequest {

    @NotBlank(message = "Field cannot be blank")
    private String course;

    @NotNull(message = "student Id is required")
    private Integer studentId;
}
