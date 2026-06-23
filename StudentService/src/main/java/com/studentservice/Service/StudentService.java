package com.studentservice.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.studentservice.DTO.CourseResponse;
import com.studentservice.DTO.StudentCourseResponse;
import com.studentservice.DTO.StudentRequest;
import com.studentservice.DTO.StudentResponse;
import com.studentservice.Entity.Student;
import com.studentservice.Exception.ResourceNotFoundException;
import com.studentservice.Repository.StudentRepository;
import com.studentservice.client.CourseClient;

import java.util.List;

@Service
@RequiredArgsConstructor

public class StudentService {

    private final StudentRepository repository;
    private final CourseClient courseClient;

    public StudentResponse save(StudentRequest request) {

        Student student = Student.builder()
                .name(request.getName())
                .email(request.getEmail())
                .build();

        Student saved = repository.save(student);

        return mapToResponse(saved);
    }

    public List<StudentResponse> getAllStudents() {
        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public StudentResponse getStudentById(Long id) {

        Student student = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        return mapToResponse(student);
    }

    private StudentResponse mapToResponse(Student student) {

        return StudentResponse.builder()
                .id(student.getId())
                .name(student.getName())
                .email(student.getEmail())
                .build();
    }

    public StudentCourseResponse getStudentWithCourse(
            Long studentId,
            Long courseId) {

        Student student = repository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student not found"));

        CourseResponse course = courseClient.getCourseById(courseId);

        return StudentCourseResponse.builder()
                .studentId(student.getId())
                .studentName(student.getName())
                .courseId(course.getId())
                .courseTitle(course.getTitle())
                .duration(course.getDuration())
                .build();
    }
}