package com.firstproject.studentmanagement.service.impl;

import com.firstproject.studentmanagement.dto.CourseDTO;
import com.firstproject.studentmanagement.dto.StudentDTO;
import com.firstproject.studentmanagement.model.Students;
import com.firstproject.studentmanagement.repository.StudentRepository;
import com.firstproject.studentmanagement.service.StudentService;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.querydsl.QPageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;


@Service
@Transactional
public class StudentServiceImpl implements StudentService {

    private static final Logger log= LoggerFactory.getLogger(CourseServiceImpl.class);

    private final StudentRepository studentRepository;
    private final ModelMapper mapper;

    public StudentServiceImpl(StudentRepository studentRepository,ModelMapper mapper){
        this.studentRepository=studentRepository;
        this.mapper=mapper;
    }


    @Override
    public boolean existsByEmailIgnoreCase(String email) {
        log.info("email from create student");
        return studentRepository.existsByEmailIgnoreCase(email);
    }


    @Override
    public StudentDTO createStudent(StudentDTO studentDTO) {
        log.info("saving student data ");

        Students student=mapper.map(studentDTO,Students.class);
        Students saved=studentRepository.save(student);

        return mapper.map(saved,StudentDTO.class);
    }



    @Override
    public Page<StudentDTO> getStudents(int page, int size) {
        log.info("list of student from:{}",page);

        PageRequest pageRequest= PageRequest.of(page, size, Sort.by(Sort.Direction.DESC,"id"));

        return studentRepository.findByActiveTrue(pageRequest)
                .map(students -> mapper.map(students,StudentDTO.class));
    }



    @Override
    @Transactional(readOnly = true)
    public StudentDTO getStudentById(Long id) {

        Students student=studentRepository.findById(id).
                orElseThrow(()->new RuntimeException("no student found"));


        return mapper.map(student,StudentDTO.class);
    }





    @Override
    public boolean existsByEmailIgnoreCaseAndIdNot(String email,Long id) {
        log.info("email from update student");

        return studentRepository.existsByEmailIgnoreCaseAndIdNot(email,id);
    }


    @Override
    public StudentDTO updateStudent(Long id, StudentDTO studentDTO) {

        Students student=studentRepository.findById(id)
                .orElseThrow(()->new RuntimeException("no student found"));

        mapper.map(studentDTO,student);

        Students updated=studentRepository.save(student);

        return mapper.map(updated,StudentDTO.class);
    }



    @Override
    public List<StudentDTO> getAllStudent() {

        return studentRepository.findByActiveTrue().stream()
                .map(student->mapper.map(student,StudentDTO.class))
                .collect(Collectors.toList());
    }








}
