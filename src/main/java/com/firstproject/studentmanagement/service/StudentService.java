package com.firstproject.studentmanagement.service;

import com.firstproject.studentmanagement.dto.StudentDTO;
import com.firstproject.studentmanagement.model.Students;
import org.springframework.data.domain.Page;

public interface StudentService {

    boolean existsByEmailIgnoreCase(String email);
    StudentDTO createStudent(StudentDTO studentDTO);

    Page<StudentDTO> getStudents(int page, int size);

    StudentDTO getStudentById(Long id);


    boolean existsByEmailIgnoreCaseAndIdNot(String email, Long id);
    StudentDTO updateStudent(Long id,StudentDTO studentDTO);



}
