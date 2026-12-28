package com.firstproject.studentmanagement.dto;

public class DashboardStatsDTO {

    private long totalStudent;
    private long totalCourses;
    private String topPerformingCourse;
    private long studentsEnrolledThisMonth;


    public long getStudentsEnrolledThisMonth() {
        return studentsEnrolledThisMonth;
    }

    public void setStudentsEnrolledThisMonth(long studentsEnrolledThisMonth) {
        this.studentsEnrolledThisMonth = studentsEnrolledThisMonth;
    }

    public String getTopPerformingCourse() {
        return topPerformingCourse;
    }

    public void setTopPerformingCourse(String topPerformingCourse) {
        this.topPerformingCourse = topPerformingCourse;
    }

    public long getTotalCourses() {
        return totalCourses;
    }

    public void setTotalCourses(long totalCourses) {
        this.totalCourses = totalCourses;
    }

    public long getTotalStudent() {
        return totalStudent;
    }

    public void setTotalStudent(long totalStudent) {
        this.totalStudent = totalStudent;
    }
}
