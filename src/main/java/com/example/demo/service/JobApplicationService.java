package com.example.demo.service;

import com.example.demo.DTO.JobApplicationDto;
import com.example.demo.model.JobApplication;
import com.example.demo.model.Status;
import com.example.demo.repository.JobApplicationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class JobApplicationService {
    private final JobApplicationRepository repository;

    public JobApplicationService(JobApplicationRepository repository) {
        this.repository = repository;
    }

    public List<JobApplicationDto> findAllApplication() {
        return repository.findAll()
                .stream()
                .map(entity -> new JobApplicationDto(
                        entity.getId(),
                        entity.getCompanyName(),
                        entity.getPosition(),
                        entity.getStatus()
                )).toList();
    }
}
