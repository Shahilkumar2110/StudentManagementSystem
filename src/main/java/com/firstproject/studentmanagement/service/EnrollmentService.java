package com.firstproject.studentmanagement.service;

import com.firstproject.studentmanagement.dto.EnrollmentDTO;
import com.firstproject.studentmanagement.dto.EnrollmentSummaryDTO;
import org.springframework.data.domain.Page;

import java.util.List;


public interface EnrollmentService {

    void enrollStudentToCourses(EnrollmentDTO enrollmentDTO);

    Page<EnrollmentSummaryDTO> getEnrolledStudents(int page, int size);

    EnrollmentSummaryDTO getEnrolledStudentCourseDetails(Long studentId);

    List<EnrollmentSummaryDTO> getRecentlyEnrolledStudent();


}
