// package com.datarescue.entity;

// import jakarta.persistence.*;

// import java.time.LocalDateTime;

// @Entity
// @Table(name = "datasets")
// public class Dataset {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;

//     @Column(nullable = false)
//     private String fileName;

//     @Column(nullable = false)
//     private String fileType;

//     private Long fileSize;

//     private Integer totalRows;

//     private Integer totalColumns;

//     private Integer missingValues;

//     private Integer duplicateRows;

//     private Double qualityScore;

//     @Lob
//     @Column(columnDefinition = "LONGBLOB")
//     private byte[] fileData;

//     @Column(nullable = false)
//     private LocalDateTime uploadedAt;


//     public Dataset() {
//     }


//     public Long getId() {
//         return id;
//     }

//     public void setId(Long id) {
//         this.id = id;
//     }


//     public String getFileName() {
//         return fileName;
//     }

//     public void setFileName(String fileName) {
//         this.fileName = fileName;
//     }


//     public String getFileType() {
//         return fileType;
//     }

//     public void setFileType(String fileType) {
//         this.fileType = fileType;
//     }


//     public Long getFileSize() {
//         return fileSize;
//     }

//     public void setFileSize(Long fileSize) {
//         this.fileSize = fileSize;
//     }


//     public Integer getTotalRows() {
//         return totalRows;
//     }

//     public void setTotalRows(Integer totalRows) {
//         this.totalRows = totalRows;
//     }


//     public Integer getTotalColumns() {
//         return totalColumns;
//     }

//     public void setTotalColumns(Integer totalColumns) {
//         this.totalColumns = totalColumns;
//     }


//     public Integer getMissingValues() {
//         return missingValues;
//     }

//     public void setMissingValues(Integer missingValues) {
//         this.missingValues = missingValues;
//     }


//     public Integer getDuplicateRows() {
//         return duplicateRows;
//     }

//     public void setDuplicateRows(Integer duplicateRows) {
//         this.duplicateRows = duplicateRows;
//     }


//     public Double getQualityScore() {
//         return qualityScore;
//     }

//     public void setQualityScore(Double qualityScore) {
//         this.qualityScore = qualityScore;
//     }


//     public byte[] getFileData() {
//         return fileData;
//     }

//     public void setFileData(byte[] fileData) {
//         this.fileData = fileData;
//     }


//     public LocalDateTime getUploadedAt() {
//         return uploadedAt;
//     }

//     public void setUploadedAt(LocalDateTime uploadedAt) {
//         this.uploadedAt = uploadedAt;
//     }

// }


















package com.datarescue.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "datasets")
public class Dataset {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String fileName;

    @Column(nullable = false)
    private String fileType;

    private Long fileSize;

    private Integer totalRows;

    private Integer totalColumns;

    private Integer missingValues;

    private Integer duplicateRows;

    private Double qualityScore;

    @JsonIgnore
    @Lob
    @Column(columnDefinition = "LONGBLOB")
    private byte[] fileData;

    // Saved cleaned Excel file
    @JsonIgnore
    @Lob
    @Column(columnDefinition = "LONGBLOB")
    private byte[] cleanedFileData;

    private String cleanedFileName;

    private boolean cleaned = false;

    private LocalDateTime cleanedAt;

    // Saved cleaning report information
    private Integer originalRows;
    private Integer cleanedRows;
    private Integer originalColumns;
    private Integer cleanedColumns;
    private Integer removedColumns;
    private Integer repeatedHeaderRows;
    private Integer cleanedDuplicateRows;

    private Double originalQualityScore;
    private Double cleanedQualityScore;
    private Double qualityImprovement;

    @Column(nullable = false)
    private LocalDateTime uploadedAt;

    public Dataset() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getFileType() {
        return fileType;
    }

    public void setFileType(String fileType) {
        this.fileType = fileType;
    }

    public Long getFileSize() {
        return fileSize;
    }

    public void setFileSize(Long fileSize) {
        this.fileSize = fileSize;
    }

    public Integer getTotalRows() {
        return totalRows;
    }

    public void setTotalRows(Integer totalRows) {
        this.totalRows = totalRows;
    }

    public Integer getTotalColumns() {
        return totalColumns;
    }

    public void setTotalColumns(Integer totalColumns) {
        this.totalColumns = totalColumns;
    }

    public Integer getMissingValues() {
        return missingValues;
    }

    public void setMissingValues(Integer missingValues) {
        this.missingValues = missingValues;
    }

    public Integer getDuplicateRows() {
        return duplicateRows;
    }

    public void setDuplicateRows(Integer duplicateRows) {
        this.duplicateRows = duplicateRows;
    }

    public Double getQualityScore() {
        return qualityScore;
    }

    public void setQualityScore(Double qualityScore) {
        this.qualityScore = qualityScore;
    }

    public byte[] getFileData() {
        return fileData;
    }

    public void setFileData(byte[] fileData) {
        this.fileData = fileData;
    }

    public byte[] getCleanedFileData() {
        return cleanedFileData;
    }

    public void setCleanedFileData(byte[] cleanedFileData) {
        this.cleanedFileData = cleanedFileData;
    }

    public String getCleanedFileName() {
        return cleanedFileName;
    }

    public void setCleanedFileName(String cleanedFileName) {
        this.cleanedFileName = cleanedFileName;
    }

    public boolean isCleaned() {
        return cleaned;
    }

    public void setCleaned(boolean cleaned) {
        this.cleaned = cleaned;
    }

    public LocalDateTime getCleanedAt() {
        return cleanedAt;
    }

    public void setCleanedAt(LocalDateTime cleanedAt) {
        this.cleanedAt = cleanedAt;
    }

    public Integer getOriginalRows() {
        return originalRows;
    }

    public void setOriginalRows(Integer originalRows) {
        this.originalRows = originalRows;
    }

    public Integer getCleanedRows() {
        return cleanedRows;
    }

    public void setCleanedRows(Integer cleanedRows) {
        this.cleanedRows = cleanedRows;
    }

    public Integer getOriginalColumns() {
        return originalColumns;
    }

    public void setOriginalColumns(Integer originalColumns) {
        this.originalColumns = originalColumns;
    }

    public Integer getCleanedColumns() {
        return cleanedColumns;
    }

    public void setCleanedColumns(Integer cleanedColumns) {
        this.cleanedColumns = cleanedColumns;
    }

    public Integer getRemovedColumns() {
        return removedColumns;
    }

    public void setRemovedColumns(Integer removedColumns) {
        this.removedColumns = removedColumns;
    }

    public Integer getRepeatedHeaderRows() {
        return repeatedHeaderRows;
    }

    public void setRepeatedHeaderRows(Integer repeatedHeaderRows) {
        this.repeatedHeaderRows = repeatedHeaderRows;
    }

    public Integer getCleanedDuplicateRows() {
        return cleanedDuplicateRows;
    }

    public void setCleanedDuplicateRows(Integer cleanedDuplicateRows) {
        this.cleanedDuplicateRows = cleanedDuplicateRows;
    }

    public Double getOriginalQualityScore() {
        return originalQualityScore;
    }

    public void setOriginalQualityScore(Double originalQualityScore) {
        this.originalQualityScore = originalQualityScore;
    }

    public Double getCleanedQualityScore() {
        return cleanedQualityScore;
    }

    public void setCleanedQualityScore(Double cleanedQualityScore) {
        this.cleanedQualityScore = cleanedQualityScore;
    }

    public Double getQualityImprovement() {
        return qualityImprovement;
    }

    public void setQualityImprovement(Double qualityImprovement) {
        this.qualityImprovement = qualityImprovement;
    }

    public LocalDateTime getUploadedAt() {
        return uploadedAt;
    }

    public void setUploadedAt(LocalDateTime uploadedAt) {
        this.uploadedAt = uploadedAt;
    }
}
