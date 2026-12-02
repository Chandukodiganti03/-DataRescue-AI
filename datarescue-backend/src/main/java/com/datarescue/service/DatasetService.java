package com.datarescue.service;

import com.datarescue.entity.Dataset;
import com.datarescue.repository.DatasetRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;

@Service
public class DatasetService {

    private final DatasetRepository datasetRepository;

    public DatasetService(DatasetRepository datasetRepository) {
        this.datasetRepository = datasetRepository;
    }

    public List<Dataset> getAllDatasets() {
        return datasetRepository.findAllByDeletedFalse();
    }

    public Dataset getDatasetById(Long id) {
        return datasetRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Dataset not found"));
    }

    public Dataset saveDataset(Dataset dataset) {
        return datasetRepository.save(dataset);
    }

    @Transactional
    public void deleteDataset(Long id) {
        Dataset dataset = getDatasetById(id);
        dataset.setDeleted(true);
        datasetRepository.save(dataset);
    }
}
