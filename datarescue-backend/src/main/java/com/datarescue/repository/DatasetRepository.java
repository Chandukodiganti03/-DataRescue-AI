package com.datarescue.repository;

import java.util.List;
import java.util.Optional;

import com.datarescue.entity.Dataset;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DatasetRepository extends JpaRepository<Dataset, Long> {

    // Active datasets
    List<Dataset> findAllByDeletedFalse();

    List<Dataset> findAllByDeletedFalseAndOwner_Id(Long ownerId);

    Optional<Dataset> findByIdAndDeletedFalse(Long id);

    Optional<Dataset> findByIdAndDeletedFalseAndOwner_Id(Long id, Long ownerId);

    // Deleted datasets (ADMIN use)
    List<Dataset> findAllByDeletedTrue();

    Optional<Dataset> findByIdAndDeletedTrue(Long id);

    // Existing unowned datasets
    List<Dataset> findAllByDeletedFalseAndOwnerIsNull();
}
