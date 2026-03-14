package com.example.demo.service;

import com.example.demo.dto.UpdateRolesDto;
import com.example.demo.dto.UserRolesDto;
import com.example.demo.repository.AppUserRepository;
import jakarta.transaction.Transactional;
import org.springframework.security.access.prepost.PreAuthorize;

public class UserAdminService {

    private final AppUserRepository appUserRepo;

    public UserAdminService(AppUserRepository appUserRepo) {
        this.appUserRepo = appUserRepo;
    }

    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public void updateRoles(String userame, UpdateRolesDto dto) {
        var user =  appUserRepo.findByUsername(userame)
                            .orElseThrow(() -> new RuntimeException("Username not found: " + userame));

        user.setRoles(dto.roles());

        appUserRepo.save(user);
    }

    public UserRolesDto getRoles(String userame) {
        var user =  appUserRepo.findByUsername(userame)
                               .orElseThrow(() -> new RuntimeException("Usern not found: " + userame));

        return new UserRolesDto(user.getUsername(), user.getRoles());
    }
}
