package com.example.demo;

import com.example.demo.model.JobApplication;
import com.example.demo.model.Status;
import com.example.demo.repository.JobApplicationRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {
    private final JobApplicationRepository repository;

    public DataLoader(JobApplicationRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) throws Exception {
        JobApplication app1 = JobApplication.builder()
                .companyName("Google")
                .position("Junior Java Dev")
                .status(Status.APPLIED)
                .build();
        JobApplication app2 = JobApplication.builder()
                .companyName("Netflix")
                .position("Backend Developer")
                .status(Status.REJECTED)
                .build();

        JobApplication app3 = JobApplication.builder()
                .companyName("Allegro")
                .position("Java Intern")
                .status(Status.INTERVIEW)
                .build();
        repository.saveAll(List.of(app1,app2,app3));
        System.out.println("dane załadowane do bazy");
    }


}
