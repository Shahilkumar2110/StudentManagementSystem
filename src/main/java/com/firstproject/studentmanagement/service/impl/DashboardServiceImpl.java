package com.firstproject.studentmanagement.service.impl;

import com.firstproject.studentmanagement.dto.DashboardStatsDTO;
import com.firstproject.studentmanagement.repository.CourseRepository;
import com.firstproject.studentmanagement.repository.EnrollmentRepository;
import com.firstproject.studentmanagement.repository.StudentRepository;
import com.firstproject.studentmanagement.service.DashBoardService;
import org.modelmapper.internal.bytebuddy.asm.Advice;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.YearMonth;
import java.util.Map;
import java.util.stream.Collectors;


@Service
public class DashboardServiceImpl implements DashBoardService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final EnrollmentRepository enrollmentRepository;

    DashboardServiceImpl(StudentRepository studentRepository,
                         CourseRepository courseRepository,
                         EnrollmentRepository enrollmentRepository){
        this.studentRepository=studentRepository;
        this.courseRepository=courseRepository;
        this.enrollmentRepository=enrollmentRepository;
    }




    @Override
    public DashboardStatsDTO getDashBoardStats() {

        long totalStudent=studentRepository.count();
        long totalCourse=courseRepository.count();

        String topPerformingCourse=getTopPerformingCourse();

        YearMonth currentMonth=YearMonth.now();
        LocalDateTime startDate=currentMonth.atDay(1).atStartOfDay();
        LocalDateTime endDate=currentMonth.atEndOfMonth().atTime(LocalTime.MAX);

        long studentEnrolledThisMonth =enrollmentRepository.countDistinctStudentByEnrollDateBetween(startDate,endDate);

        DashboardStatsDTO dashboardStatsDTO=new DashboardStatsDTO();
        dashboardStatsDTO.setTotalCourses(totalCourse);
        dashboardStatsDTO.setTotalStudents(totalStudent);
        dashboardStatsDTO.setStudentsEnrolledThisMonth(studentEnrolledThisMonth);
        dashboardStatsDTO.setTopPerformingCourse(topPerformingCourse);

        return dashboardStatsDTO;

    }

    private String getTopPerformingCourse(){

        return enrollmentRepository.findAll()
                .stream()
                .collect(Collectors.groupingBy(e-> e.getCourse().getCourseCode(), Collectors.counting()))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("N/A");
    }






}
