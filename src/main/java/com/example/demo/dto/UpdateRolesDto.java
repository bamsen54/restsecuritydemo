package com.example.demo.dto;

import com.example.demo.security.Role;
import jakarta.validation.constraints.NotEmpty;

import java.util.Set;

public record UpdateRolesDto(
        @NotEmpty Set<Role> roles
) {
}
