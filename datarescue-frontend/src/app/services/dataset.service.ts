import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';

export interface Dataset {
  id: number;
  fileName: string;
  fileType: string;
  fileSize: number;
  totalRows: number;
  totalColumns: number;
  missingValues: number;
  duplicateRows: number;
  qualityScore: number;
  cleaned: boolean;
  uploadedAt: string;
}

export interface DatasetPreview {
  fileName: string;
  columns: string[];
  rows: string[][];
}

export interface ColumnIssue {
  columnName: string;
  missingCount: number;
  missingPercentage: number;
}

export interface CleaningReport {
  fileName: string;
  originalRows: number;
  cleanedRows: number;
  originalColumns: number;
  cleanedColumns: number;
  removedColumns: number;
  repeatedHeaderRows: number;
  duplicateRows: number;
  originalQualityScore: number;
  cleanedQualityScore: number;
  qualityImprovement: number;
  qualityStatus: string;
  qualityExplanation: string;
  missingValues: number;
  duplicateRecordsDetected: number;
  emptyColumnsDetected: number;
  columnsWithMissingValues: ColumnIssue[];
  recommendations: string[];
}

@Injectable({
  providedIn: 'root'
})
export class DatasetService {

  private apiUrl = environment.apiUrl;

  constructor(private http: HttpClient) {}

  analyzeDataset(file: File): Observable<Dataset> {
    const formData = new FormData();
    formData.append('file', file);

    return this.http.post<Dataset>(
      `${this.apiUrl}/excel/analyze`,
      formData
    );
  }

  getDatasets(): Observable<Dataset[]> {
    return this.http.get<Dataset[]>(
      `${this.apiUrl}/datasets`
    );
  }

  getDeletedDatasets(): Observable<Dataset[]> {
  return this.http.get<Dataset[]>(
    `${this.apiUrl}/datasets/deleted`
  );
}

restoreDataset(id: number): Observable<string> {
  return this.http.put(
    `${this.apiUrl}/datasets/${id}/restore`,
    null,
    { responseType: 'text' }
  );
}


  getDatasetById(id: number): Observable<Dataset> {
    return this.http.get<Dataset>(
      `${this.apiUrl}/datasets/${id}`
    );
  }

  previewDataset(id: number): Observable<DatasetPreview> {
    return this.http.get<DatasetPreview>(
      `${this.apiUrl}/excel/preview/${id}`
    );
  }

  deleteDataset(id: number): Observable<string> {
    return this.http.delete(
      `${this.apiUrl}/datasets/${id}`,
      { responseType: 'text' }
    );
  }


  cleanDataset(id: number): Observable<string> {
  return this.http.post(
    `${this.apiUrl}/clean/${id}`,
    null,
    { responseType: 'text' }
  );
}



  downloadCleanedDataset(id: number): Observable<Blob> {
    return this.http.get(
      `${this.apiUrl}/clean/${id}`,
      { responseType: 'blob' }
    );
  }

  getCleaningReport(id: number): Observable<CleaningReport> {
    return this.http.get<CleaningReport>(
      `${this.apiUrl}/clean/${id}/report`
    );
  }
}
