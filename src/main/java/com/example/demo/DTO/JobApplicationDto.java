package com.example.demo.DTO;

import com.example.demo.model.Status;

public record JobApplicationDto(
        Long id,
        String companyName,
        String position,
        Status status) {
}
