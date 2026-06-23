package com.courseservices.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.courseservices.Entity.Course;

public interface CourseRepository
        extends JpaRepository<Course, Long> {
}