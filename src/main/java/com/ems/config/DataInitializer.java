package com.ems.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.ems.entity.Role;
import com.ems.entity.User;
import com.ems.repository.RoleRepository;
import com.ems.repository.UserRepository;

@Component
public class DataInitializer implements CommandLineRunner {

	@Autowired
	private RoleRepository roleRepo;
	
	@Autowired
	private UserRepository userRepo;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Override
	public void run(String... args) {
		 // Create ADMIN role if not exists
        Role adminRole =
                roleRepo.findByName("ADMIN")
                .orElseGet(() -> {
                    Role newRole = new Role();
                    newRole.setName("ADMIN");
                    return roleRepo.save(newRole);
                });

        // Create USER role if not exists
        Role userRole =
                roleRepo.findByName("USER")
                .orElseGet(() -> {
                    Role newRole = new Role();
                    newRole.setName("USER");
                    return roleRepo.save(newRole);
                });

        // Create default admin user
        if (userRepo.count() == 0) {

            User admin = new User();

            admin.setUsername("admin");

            admin.setPassword(
                    passwordEncoder.encode("admin123")
            );

            admin.setRole(adminRole);

            userRepo.save(admin);

            System.out.println("Default Admin created");
	}
	}
}
