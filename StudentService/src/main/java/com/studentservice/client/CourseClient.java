package com.studentservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import com.studentservice.DTO.CourseResponse;

@FeignClient(
        name = "course-service",
        url = "http://localhost:8082"
)
public interface CourseClient {

    @GetMapping("/courses/{id}")
    CourseResponse getCourseById(
            @PathVariable Long id
    );
}