package com.datarescue.controller;

import com.datarescue.entity.Dataset;
import com.datarescue.entity.User;
import com.datarescue.repository.DatasetRepository;
import com.datarescue.service.DatasetAccessService;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/datasets")
@CrossOrigin(origins = "${APP_CORS_ORIGIN:http://localhost:4200}")
public class DatasetController {

    private final DatasetAccessService datasetAccessService;
    private final DatasetRepository datasetRepository;

    public DatasetController(
            DatasetAccessService datasetAccessService,
            DatasetRepository datasetRepository) {
        this.datasetAccessService = datasetAccessService;
        this.datasetRepository = datasetRepository;
    }

    // ADMIN sees all active datasets; USER sees only their own.
    @GetMapping
    public ResponseEntity<List<Dataset>> getAllDatasets(
            @AuthenticationPrincipal Jwt jwt) {

        User user = datasetAccessService.getCurrentUser(jwt);

        if (user.getRole() == User.Role.ADMIN) {
            return ResponseEntity.ok(
                    datasetRepository.findAllByDeletedFalse());
        }

        return ResponseEntity.ok(
                datasetRepository.findAllByDeletedFalseAndOwner_Id(user.getId()));
    }

    // ADMIN-only: list deleted datasets.
    @GetMapping("/deleted")
    public ResponseEntity<List<Dataset>> getDeletedDatasets(
            @AuthenticationPrincipal Jwt jwt) {

        User user = datasetAccessService.getCurrentUser(jwt);

        if (user.getRole() != User.Role.ADMIN) {
            return ResponseEntity.status(403).build();
        }

        return ResponseEntity.ok(datasetRepository.findAllByDeletedTrue());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Dataset> getDatasetById(
            @PathVariable Long id,
            @AuthenticationPrincipal Jwt jwt) {

        User user = datasetAccessService.getCurrentUser(jwt);

        return ResponseEntity.ok(
                datasetAccessService.getAccessibleDataset(id, user));
    }

    // Soft delete: preserve the dataset and its Excel file data.
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDataset(
            @PathVariable Long id,
            @AuthenticationPrincipal Jwt jwt) {

        User user = datasetAccessService.getCurrentUser(jwt);

        Dataset dataset =
                datasetAccessService.getAccessibleDataset(id, user);

        dataset.setDeleted(true);
        datasetRepository.save(dataset);

        return ResponseEntity.ok("Dataset moved to deleted datasets");
    }

    // ADMIN-only: restore a previously deleted dataset.
    @PutMapping("/{id}/restore")
    public ResponseEntity<String> restoreDataset(
            @PathVariable Long id,
            @AuthenticationPrincipal Jwt jwt) {

        User user = datasetAccessService.getCurrentUser(jwt);

        if (user.getRole() != User.Role.ADMIN) {
            return ResponseEntity.status(403).build();
        }

        Dataset dataset = datasetRepository.findByIdAndDeletedTrue(id)
                .orElseThrow(() -> new org.springframework.web.server.ResponseStatusException(
                        org.springframework.http.HttpStatus.NOT_FOUND,
                        "Deleted dataset not found"));

        dataset.setDeleted(false);
        datasetRepository.save(dataset);

        return ResponseEntity.ok("Dataset restored successfully");
    }
}
