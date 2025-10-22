package com.nour.employe;

import com.nour.employe.entities.Employe;
import com.nour.employe.repos.EmployeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class EmployeMicroserviceApplication {

    public static void main(String[] args) {
        SpringApplication.run(EmployeMicroserviceApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(EmployeRepository employeRepository) {
        return args -> {
            employeRepository.save(Employe.builder()
                    .empName("Amira ben salah")
                    .empCode("123")
                    .build());
            employeRepository.save(Employe.builder()
                    .empName("Youssef zaidi")
                    .empCode("147")
                    .build());
        };
    }

}
