package com.studentservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import com.studentservice.DTO.CourseResponse;


@FeignClient(name = "COURSE-SERVICES")
public interface CourseClient {
    
    @GetMapping("/courses/{id}")
    CourseResponse getCourseById(
            @PathVariable Long id
    );


    @GetMapping("/courses/instance")
    String getInstance();
}