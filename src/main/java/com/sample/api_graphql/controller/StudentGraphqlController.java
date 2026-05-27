package com.sample.api_graphql.controller;

import com.sample.api_graphql.model.Student;
import com.sample.api_graphql.repository.StudentRepository;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class StudentGraphqlController {

    private final StudentRepository repository;

    public StudentGraphqlController(StudentRepository repository) {
        this.repository = repository;
    }

    @QueryMapping
    public Student student(@Argument Long id) {
        return repository.findById(id).orElse(null);
    }

    @QueryMapping
    public List<Student> students() {
        return repository.findAll();
    }

    @QueryMapping
    public Student studentByEmail(@Argument String email) {
        return repository.findByEmail(email).orElse(null);
    }

    @MutationMapping
    public Student createStudent(@Argument String name, @Argument String email, @Argument Integer age) {
        Student student = new Student(null, name, email, age);
        return repository.save(student);
    }
}
