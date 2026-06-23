package com.studentservice.Controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import com.studentservice.DTO.StudentCourseResponse;
import com.studentservice.DTO.StudentRequest;
import com.studentservice.DTO.StudentResponse;
import com.studentservice.Service.StudentService;
import com.studentservice.client.CourseClient;

import jakarta.validation.Valid;

import java.util.List;



@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService service;


    private final CourseClient courseClient;
    @GetMapping("/test-lb")
public String testLoadBalancer() {
    return courseClient.getInstance();
}
    @PostMapping
    public StudentResponse createStudent(
            @Valid @RequestBody StudentRequest request) {

        return service.save(request);
    }

    @GetMapping
    public List<StudentResponse> getAllStudents() {
        return service.getAllStudents();
    }

    @GetMapping("/{id}")
    public StudentResponse getStudent(@PathVariable Long id) {
        return service.getStudentById(id);
    }

    @GetMapping("/{studentId}/course/{courseId}")
    public StudentCourseResponse getStudentCourse(
            @PathVariable Long studentId,
            @PathVariable Long courseId) {

        return service.getStudentWithCourse(
                studentId,
                courseId);
    }
}