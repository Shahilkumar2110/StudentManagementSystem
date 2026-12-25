package com.firstproject.studentmanagement.repository;



import com.firstproject.studentmanagement.model.Students;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Students,Long> {

    boolean existsByEmailIgnoreCase(String email);

    Page<Students> findByActiveTrue(Pageable pageable );

    boolean existsByEmailIgnoreCaseAndIdNot(String email, Long id);




}
