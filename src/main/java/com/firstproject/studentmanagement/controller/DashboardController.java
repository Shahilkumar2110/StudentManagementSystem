package com.firstproject.studentmanagement.controller;


import com.firstproject.studentmanagement.service.DashBoardService;
import com.firstproject.studentmanagement.service.EnrollmentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {


    private static final Logger log= LoggerFactory.getLogger(EnrollmentController.class);



    private final EnrollmentService enrollmentService;
    private final DashBoardService dashBoardService;

    DashboardController(EnrollmentService enrollmentService,
                        DashBoardService dashBoardService){
        this.enrollmentService=enrollmentService;
        this.dashBoardService=dashBoardService;
    }


    @GetMapping("/dashboard")
    public String dashboard(Model model){
        model.addAttribute("dashboardStats",dashBoardService.getDashBoardStats());
        model.addAttribute("students",enrollmentService.getRecentlyEnrolledStudent());

        return "dashboard";
    }



}
