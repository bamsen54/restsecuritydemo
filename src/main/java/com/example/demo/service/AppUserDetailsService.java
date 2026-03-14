package com.example.demo.service;

import com.example.demo.repository.AppUserRepository;
import com.example.demo.security.AppUser;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
public class AppUserDetailsService implements UserDetailsService {

    private final AppUserRepository repo;

    public AppUserDetailsService(AppUserRepository repo) {
        this.repo = repo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        AppUser u = repo.findByUsername(username)
                        .orElseThrow(() -> new UsernameNotFoundException("Username not found: " + username));

        var authorities = u.getRoles().stream()
                                      .map(r -> new SimpleGrantedAuthority("ROLE_" + r.name()))
                                      .collect(Collectors.toSet());

        return User.withUsername(u.getUsername())
                   .password(u.getPassword())
                   .authorities(authorities)
                   .build();
    }
}