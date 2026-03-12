package com.example.demo.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record StudentCreateDto(
    @NotBlank @Size(max=50) String firstName,
    @NotBlank @Size(max=50) String lastName,
    @NotBlank @Email @Size(max=100) String email
)
{
}
