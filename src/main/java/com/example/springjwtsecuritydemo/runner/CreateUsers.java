package com.example.springjwtsecuritydemo.runner;

import com.example.springjwtsecuritydemo.entity.Role;
import com.example.springjwtsecuritydemo.entity.Users;
import com.example.springjwtsecuritydemo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CreateUsers implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        Boolean exists = userRepository.existsByUsername("admin");
        if (exists) {
            System.out.println("Username already exists");
        } else {
            Users users = new Users(null, "admin", passwordEncoder.encode("123"), Role.ROLE_ADMIN);
            userRepository.save(users);
        }
    }
}
