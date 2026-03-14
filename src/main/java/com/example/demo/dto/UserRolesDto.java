package com.example.demo.dto;

import com.example.demo.security.Role;

import java.util.Set;

public record UserRolesDto(
        String username,
        Set<Role> roles
) {
}
