package com.example.demo.config;

import com.example.demo.repository.AppUserRepository;
import com.example.demo.security.AppUser;
import com.example.demo.security.Role;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Set;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(AppUserRepository appUserRepo, PasswordEncoder passwordEncoder) {

        return args -> {

            if(appUserRepo.count() == 0) {

                AppUser admin1 = new AppUser("sara", passwordEncoder.encode("1234"), Set.of(Role.ADMIN), null);
                AppUser admin2 = new AppUser("simon", passwordEncoder.encode("1234"), Set.of(Role.ADMIN), null);
                AppUser user1  = new AppUser("thomas", passwordEncoder.encode("wigell"), Set.of(Role.USER), null);

                appUserRepo.saveAll(List.of(admin1, admin2, user1));
                System.out.println("admin1, admin2 and user1 created");
            }
        };
    }
}
