package com.datarescue.auth;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.datarescue.entity.Dataset;
import com.datarescue.entity.User;
import com.datarescue.repository.DatasetRepository;
import com.datarescue.repository.UserRepository;

@Component
public class AdminBootstrap implements CommandLineRunner {

    private final UserRepository userRepository;
    private final DatasetRepository datasetRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.admin.email}")
    private String adminEmail;

    @Value("${app.admin.password}")
    private String adminPassword;

    public AdminBootstrap(
            UserRepository userRepository,
            DatasetRepository datasetRepository,
            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.datasetRepository = datasetRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void run(String... args) {

        String email = adminEmail.trim().toLowerCase();

        User admin = userRepository.findByEmail(email).orElseGet(() -> {
            User newAdmin = new User();
            newAdmin.setDisplayName("DataRescue Admin");
            newAdmin.setEmail(email);
            newAdmin.setPassword(passwordEncoder.encode(adminPassword));
            newAdmin.setRole(User.Role.ADMIN);
            newAdmin.setEnabled(true);

            return userRepository.save(newAdmin);
        });

        // Ensure the configured admin account has ADMIN privileges.
        admin.setRole(User.Role.ADMIN);
        admin.setEnabled(true);
        admin = userRepository.save(admin);

        System.out.println("ADMIN account verified: " + email);

        // Assign existing unowned datasets to the ADMIN account.
        List<Dataset> unassignedDatasets =
                datasetRepository.findAllByDeletedFalseAndOwnerIsNull();

        for (Dataset dataset : unassignedDatasets) {
            dataset.setOwner(admin);
        }

        if (!unassignedDatasets.isEmpty()) {
            datasetRepository.saveAll(unassignedDatasets);
        }

        System.out.println(
                "Existing datasets assigned to ADMIN: " +
                unassignedDatasets.size()
        );
    }
}
