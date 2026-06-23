package com.courseservices.Controller;


import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import com.courseservices.DTO.CourseRequest;
import com.courseservices.DTO.CourseResponse;
import com.courseservices.Service.CourseService;

import java.util.List;

import javax.validation.Valid;

@RestController
@RequestMapping("/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService service;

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
