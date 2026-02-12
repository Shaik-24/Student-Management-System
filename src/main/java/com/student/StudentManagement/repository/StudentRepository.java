package com.student.StudentManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.student.StudentManagement.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
	
}

