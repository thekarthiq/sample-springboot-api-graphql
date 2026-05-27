package com.sample.api_graphql.config;

import com.sample.api_graphql.model.Student;
import com.sample.api_graphql.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final StudentRepository repository;

    public DataInitializer(StudentRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }

        repository.save(new Student(null, "João Silva", "joao@email.com", 20));
        repository.save(new Student(null, "Maria Souza", "maria@email.com", 22));
        repository.save(new Student(null, "Pedro Santos", "pedro@email.com", 19));
    }
}
