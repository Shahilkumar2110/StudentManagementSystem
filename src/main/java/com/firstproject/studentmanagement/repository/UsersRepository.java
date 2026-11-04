package com.firstproject.studentmanagement.repository;

import com.firstproject.studentmanagement.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsersRepository extends JpaRepository<Users,Long> {

    boolean existsByUsername(String username);

}
