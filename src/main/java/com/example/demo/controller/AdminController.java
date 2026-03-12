package com.example.demo.controller;

import jakarta.validation.Valid;
import org.apache.catalina.User;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/users")
public class AdminController {

    private final UserAdminService service;
    private final AppUserRepository appUserRepo;

    public AdminController(UserAdminService service, AppUserRepository appUserRepo) {
        this.service = service;
        this.appUserRepo = appUserRepo;
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<UserWithRolesDto> listAll(){
        return appUserRepo.findAll().steam()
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
