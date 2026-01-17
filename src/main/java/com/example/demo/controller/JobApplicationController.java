package com.example.demo.controller;

import com.example.demo.DTO.JobApplicationDto;
import com.example.demo.service.JobApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/applications")

public class JobApplicationController {

    private final JobApplicationService service;

    public JobApplicationController(JobApplicationService service) {
        this.service = service;
    }

    @GetMapping()
    public List<JobApplicationDto> getAll() {
        return service.findAllApplication();
    }

}
