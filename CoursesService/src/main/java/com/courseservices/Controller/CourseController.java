package com.courseservices.Controller;


import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import com.courseservices.DTO.CourseRequest;
import com.courseservices.DTO.CourseResponse;
import com.courseservices.Service.CourseService;

import java.util.List;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService service;



    @Value("${server.port}")
    private String port;

    @GetMapping("/instance")
    public String instance() {
        return "Running on port: " + port;
    }

    @PostMapping
    public CourseResponse createCourse(
            @Valid @RequestBody CourseRequest request) {

        return service.createCourse(request);
    }

    @GetMapping
    public List<CourseResponse> getAllCourses() {
        return service.getAllCourses();
    }

    @GetMapping("/{id}")
    public CourseResponse getCourse(
            @PathVariable Long id) {

        return service.getCourseById(id);
    }
}
