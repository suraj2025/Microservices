package com.studentservice.DTO;


import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class StudentCourseResponse {

    private Long studentId;
    private String studentName;

    private Long courseId;
    private String courseTitle;
    private String duration;
}