package com.example;

import com.example.entity.Student;
import com.example.repository.StudentRepository;
import com.example.service.StudentService;
import lombok.AllArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
@AllArgsConstructor
public class SpringdockerthymeleafApplication implements CommandLineRunner {

    private final StudentRepository studentRepository;
    public static void main(String[] args) {
        SpringApplication.run(SpringdockerthymeleafApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        studentRepository.saveAll(
                List.of(
                Student.builder().name("A").email("a@gmail.com").build(),
                Student.builder().name("B").email("b@gmail.com").build(),
                Student.builder().name("C").email("c@gmail.com").build(),
                Student.builder().name("D").email("d@gmail.com").build(),
                Student.builder().name("E").email("e@gmail.com").build(),
                Student.builder().name("F").email("f@gmail.com").build()

                ));
        IO.println("------------------------all saved--------------------------");

    }
}
