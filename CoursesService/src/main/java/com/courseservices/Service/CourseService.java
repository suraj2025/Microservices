package com.courseservices.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.courseservices.DTO.CourseRequest;
import com.courseservices.DTO.CourseResponse;
import com.courseservices.Entity.Course;
import com.courseservices.Exception.ResourceNotFoundException;
import com.courseservices.Repository.CourseRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository repository;

    public CourseResponse createCourse(
            CourseRequest request) {

        Course course = Course.builder()
                .title(request.getTitle())
                .duration(request.getDuration())
                .build();

        return mapToResponse(
                repository.save(course)
        );
    }

    public List<CourseResponse> getAllCourses() {
        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public CourseResponse getCourseById(Long id) {

        Course course = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Course not found"));

        return mapToResponse(course);
    }

    private CourseResponse mapToResponse(
            Course course) {

        return CourseResponse.builder()
                .id(course.getId())
                .title(course.getTitle())
                .duration(course.getDuration())
                .build();
    }
}