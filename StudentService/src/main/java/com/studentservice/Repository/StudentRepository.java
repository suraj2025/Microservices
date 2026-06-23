package com.studentservice.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.studentservice.Entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
}