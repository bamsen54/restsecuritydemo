package com.example.demo.controller;

import com.example.demo.dto.UpdateRolesDto;
import com.example.demo.dto.UserRolesDto;
import com.example.demo.dto.UserWithRolesDto;
import com.example.demo.repository.AppUserRepository;
import com.example.demo.service.UserAdminService;
import jakarta.validation.Valid;
import org.apache.catalina.User;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/users")
public class AdminController {

    private final AppUserRepository appUserRepo;
    private final UserAdminService service;

    public AdminController(AppUserRepository appUserRepo) {
        this.appUserRepo      = appUserRepo;
        this.service = new UserAdminService(appUserRepo);
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<UserWithRolesDto> listAll(){
        return appUserRepo.findAll().stream()
                .map(user -> new UserWithRolesDto(
                        user.getUsername(),
                        user.getRoles()
                ))
                .toList();
    }

    @PatchMapping("/{username}/roles")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> updateRoles(@PathVariable String username, @RequestBody @Valid UpdateRolesDto dto){
        service.updateRoles(username, dto);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{username}/roles")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserRolesDto> getRoles(@PathVariable String username){
        return ResponseEntity.ok(service.getRoles(username));
    }
}
