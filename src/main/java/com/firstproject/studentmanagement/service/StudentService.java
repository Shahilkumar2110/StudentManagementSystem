package com.firstproject.studentmanagement.service;

import com.firstproject.studentmanagement.dto.CourseDTO;
import com.firstproject.studentmanagement.dto.EnrollmentSummaryDTO;
import com.firstproject.studentmanagement.dto.StudentDTO;
import com.firstproject.studentmanagement.model.Students;
import org.springframework.data.domain.Page;

import java.util.List;

public interface StudentService {

    boolean existsByEmailIgnoreCase(String email);
    StudentDTO createStudent(StudentDTO studentDTO);

    Page<StudentDTO> getStudents(int page, int size);

    StudentDTO getStudentById(Long id);


    boolean existsByEmailIgnoreCaseAndIdNot(String email, Long id);
    StudentDTO updateStudent(Long id,StudentDTO studentDTO);

    List<StudentDTO> getAllStudent();


}
