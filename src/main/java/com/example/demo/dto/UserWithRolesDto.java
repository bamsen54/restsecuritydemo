package com.example.demo.dto;

import com.example.demo.security.Role;

import java.util.Set;

public record UserWithRolesDto(String username, Set<Role> roles) {
}
