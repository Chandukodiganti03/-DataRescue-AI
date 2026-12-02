package com.datarescue.service;

import com.datarescue.entity.Dataset;
import com.datarescue.entity.User;
import com.datarescue.repository.DatasetRepository;
import com.datarescue.repository.UserRepository;

import org.springframework.http.HttpStatus;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class DatasetAccessService {

    private final DatasetRepository datasetRepository;
    private final UserRepository userRepository;

    public DatasetAccessService(
            DatasetRepository datasetRepository,
            UserRepository userRepository) {
        this.datasetRepository = datasetRepository;
        this.userRepository = userRepository;
    }

    public User getCurrentUser(Jwt jwt) {
        Long userId = jwt.getClaim("uid");

        return userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED, "User not found"));
    }

    public Dataset getAccessibleDataset(Long datasetId, User user) {

        if (user.getRole() == User.Role.ADMIN) {
            return datasetRepository.findByIdAndDeletedFalse(datasetId)
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND, "Dataset not found"));
        }

        return datasetRepository
                .findByIdAndDeletedFalseAndOwner_Id(datasetId, user.getId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Dataset not found"));
    }
}
