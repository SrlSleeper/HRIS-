package com.hrsystem.com.capstone.hris.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.hrsystem.com.capstone.hris.entity.Role;
import com.hrsystem.com.capstone.hris.entity.User;
import com.hrsystem.com.capstone.hris.repository.RoleRepository;
import com.hrsystem.com.capstone.hris.repository.UserRepository;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner seedDefaults(RoleRepository roleRepository, UserRepository userRepository,
            PasswordEncoder passwordEncoder) {
        return args -> {
            Role superAdminRole = roleRepository.findByCode("SUPER_ADMIN").orElseGet(() -> {
                Role role = new Role();
                role.setCode("SUPER_ADMIN");
                role.setName("Super Admin");
                return roleRepository.save(role);
            });

            Role hrAdminRole = roleRepository.findByCode("HR_ADMIN").orElseGet(() -> {
                Role role = new Role();
                role.setCode("HR_ADMIN");
                role.setName("HR Admin");
                return roleRepository.save(role);
            });

            Role employeeRole = roleRepository.findByCode("EMPLOYEE").orElseGet(() -> {
                Role role = new Role();
                role.setCode("EMPLOYEE");
                role.setName("Employee");
                return roleRepository.save(role);
            });

            if (userRepository.findByUsername("superadmin").isEmpty()) {
                User superadmin = new User();
                superadmin.setUsername("superadmin");
                superadmin.setPassword(passwordEncoder.encode("Admin@123"));
                superadmin.getRoles().add(superAdminRole);
                superadmin.getRoles().add(hrAdminRole);
                userRepository.save(superadmin);
            }

            if (userRepository.findByUsername("employee1").isEmpty()) {
                User employee = new User();
                employee.setUsername("employee1");
                employee.setPassword(passwordEncoder.encode("Employee@123"));
                employee.getRoles().add(employeeRole);
                userRepository.save(employee);
            }
        };
    }
}
