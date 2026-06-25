package com.studentservice.DTO;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StudentCourseResponse {

    private Long studentId;
    private String studentName;

    private Long courseId;
    private String courseTitle;
    private String duration;
}