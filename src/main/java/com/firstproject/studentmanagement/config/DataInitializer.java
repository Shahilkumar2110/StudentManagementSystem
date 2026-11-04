package com.firstproject.studentmanagement.config;

import com.firstproject.studentmanagement.model.Users;
import com.firstproject.studentmanagement.repository.UsersRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;


@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner loadSampleData(UsersRepository usersRepository,
                                     PasswordEncoder passwordEncoder){

        return agrs->{

            if(!usersRepository.existsByUsername("Admin")) {
                Users users = new Users();
                users.setUsername("Admin");
                users.setPassword(passwordEncoder.encode("admin@2110"));
                users.setActive(true);
                usersRepository.save(users);
            }
        };


    }

}
