package com.courseservices.DTO;




import jakarta.validation.constraints.NotBlank;

import lombok.Data;

@Data
public class CourseRequest {

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Duration is required")
    private String duration;
}